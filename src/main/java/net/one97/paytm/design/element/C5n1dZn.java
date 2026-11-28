package net.one97.paytm.design.element;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J+\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0007¢\u0006\u0004\b*\u0010)J\u0017\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.JG\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u00152\b\b\u0002\u00102\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0007¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0003R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R!\u0010C\u001a\b\u0012\u0004\u0012\u00020/0?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u00108\u001a\u0004\bA\u0010BR!\u0010F\u001a\b\u0012\u0004\u0012\u00020/0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00108\u001a\u0004\bE\u0010BR!\u0010I\u001a\b\u0012\u0004\u0012\u00020/0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u00108\u001a\u0004\bH\u0010BR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010Q\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00108\u001a\u0004\bO\u0010PR\u001b\u0010T\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u00108\u001a\u0004\bS\u0010PR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020U0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[¨\u0006b²\u0006\f\u0010_\u001a\u00020Y8\nX\u008a\u0084\u0002²\u0006\u000e\u0010a\u001a\u0004\u0018\u00010`8\nX\u008a\u0084\u0002²\u0006\u000e\u0010a\u001a\u0004\u0018\u00010`8\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/design/element/C5n1dZn;", "Lnet/one97/paytm/design/element/SUkpKn2;", "<init>", "()V", "Landroidx/compose/ui/JQAVH;", "modifier", "", "l67YuttP", "(Landroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;I)V", "bbm3Ae8Q", "xUx1Ru", "oTNo2", "vpxfL5", "k3ZBqHt3", "gqSXcI", "Landroid/content/Context;", "context", "hYBrF", "(Landroid/content/Context;)V", "", "animFile", "", "animSpeed", "iterationCount", "aDAs2Wj", "(Landroidx/compose/ui/JQAVH;IFILandroidx/compose/runtime/SFMiYa;II)V", "ag50RLn1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "zqnm7T", "(Landroidx/compose/runtime/SFMiYa;I)V", "bPMWP", "Lnet/one97/paytm/design/element/RVm1H;", "listener", "s6YWl", "(Lnet/one97/paytm/design/element/RVm1H;)V", "", "animationFileName", "backgroundSize", "animationSize", "ii763sXT", "(Ljava/lang/String;Landroidx/compose/ui/JQAVH;FFFILandroidx/compose/runtime/SFMiYa;II)V", "onPause", "Lnet/one97/paytm/design/element/PaytmVoiceSearchConfiguration;", "njNibPNp", "Lkotlin/Lazy;", "bglEEIR", "()Lnet/one97/paytm/design/element/PaytmVoiceSearchConfiguration;", "voiceSearchConfig", "vo5p9AUA", "Lnet/one97/paytm/design/element/RVm1H;", "mListener", "Landroidx/compose/runtime/FjjWA4N;", "gmzPK", "nXpFZpm", "()Landroidx/compose/runtime/FjjWA4N;", "text", "zYD7SXW6", "jMuFaJ", "hintText", "xINpNt2d", "yCg4C59z", "useKeyboardText", "LPc/GU39Hcg;", "fdmP9GD", "LPc/GU39Hcg;", "voiceRecognition", "vskcqLTQ", "hmKWj3", "()Ljava/lang/String;", "verticalName", "pz7TsV", "lJbmTkk", "screenName", "Lnet/one97/paytm/design/element/N5eB4Pb;", "dNE3s", "Landroidx/compose/runtime/FjjWA4N;", "voiceState", "", "i2VlO", "Z", "crossIconClicked", "zigsCJW", "micIconClicked", "isPlaying", "Lcom/airbnb/lottie/HicDZW;", "composition", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5n1dZn extends SUkpKn2 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Pc.GU39Hcg voiceRecognition;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean crossIconClicked;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RVm1H mListener;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean micIconClicked;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy voiceSearchConfig = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Ln4GY
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5n1dZn.ot8ywK(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy text = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.PmBelf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5n1dZn.pI1P8L2(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy hintText = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.WNxFDvX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5n1dZn.qi41xwp(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy useKeyboardText = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.MF0hzK
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5n1dZn.oUtADv(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy verticalName = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.BfwhFBL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5n1dZn.qxaeMne0(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy screenName = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.TL9Sj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5n1dZn.ydWkWRd(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N voiceState = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(N5eB4Pb.IDLE, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N5eB4Pb.values().length];
            try {
                iArr[N5eB4Pb.LISTENING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N5eB4Pb.RESULT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N5eB4Pb.PROCESSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N5eB4Pb.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[N5eB4Pb.IDLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {
        public LNd998w() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(990279992, i10, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.onCreateView.<anonymous>.<anonymous> (PaytmVoiceSearchBottomSheetFragment.kt:137)");
            }
            C5n1dZn.this.zqnm7T(sFMiYa, 0);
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.design.element.C5n1dZn$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1612MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ C5n1dZn njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.design.element.C5n1dZn$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1613MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[N5eB4Pb.values().length];
                    try {
                        iArr[N5eB4Pb.LISTENING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[N5eB4Pb.RESULT_FOUND.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[N5eB4Pb.PROCESSING.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[N5eB4Pb.ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[N5eB4Pb.IDLE.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public C1612MY3jR(C5n1dZn c5n1dZn) {
                this.njNibPNp = c5n1dZn;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(N5eB4Pb n5eB4Pb, Continuation continuation) {
                int i10 = C1613MY3jR.eszJ2B0a[n5eB4Pb.ordinal()];
                if (i10 == 1) {
                    this.njNibPNp.gqSXcI();
                } else if (i10 == 2) {
                    this.njNibPNp.vpxfL5();
                    this.njNibPNp.ag50RLn1();
                } else if (i10 != 3) {
                    if (i10 == 4) {
                        this.njNibPNp.nXpFZpm().setValue(this.njNibPNp.bglEEIR().getErrorLocalizedText());
                        this.njNibPNp.jMuFaJ().setValue(pdEt.sFuLnGmAPXduZH);
                        this.njNibPNp.yCg4C59z().setValue(this.njNibPNp.bglEEIR().getUseKeyboardInsteadLocalizedText());
                    } else if (i10 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final N5eB4Pb invokeSuspend$lambda$0(C5n1dZn c5n1dZn) {
            return (N5eB4Pb) c5n1dZn.voiceState.getValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5n1dZn.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final C5n1dZn c5n1dZn = C5n1dZn.this;
                kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = androidx.compose.runtime.SvaBAkIt.rtsRj(new Function0() { // from class: net.one97.paytm.design.element.Qx6rZux1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5n1dZn.MY3jR.invokeSuspend$lambda$0(c5n1dZn);
                    }
                });
                C1612MY3jR c1612MY3jR = new C1612MY3jR(C5n1dZn.this);
                this.label = 1;
                if (hicDZWRtsRj.collect(c1612MY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5n1dZn.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RVm1H rVm1H = C5n1dZn.this.mListener;
            if (rVm1H != null) {
                rVm1H.kOOHmYh((String) C5n1dZn.this.nXpFZpm().getValue());
            }
            C5n1dZn.this.voiceState.setValue(N5eB4Pb.PROCESSING);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit aIDER(C5n1dZn c5n1dZn) {
        c5n1dZn.crossIconClicked = true;
        c5n1dZn.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit b2Rm3GCi(C5n1dZn c5n1dZn, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        c5n1dZn.xUx1Ru(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit dtqdTx(C5n1dZn c5n1dZn, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        c5n1dZn.l67YuttP(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit eLTtT(C5n1dZn c5n1dZn, String str, androidx.compose.ui.JQAVH jqavh, float f10, float f11, float f12, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        c5n1dZn.ii763sXT(str, jqavh, f10, f11, f12, i10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final com.airbnb.lottie.HicDZW egPsQi(com.airbnb.lottie.compose.Lx1jI lx1jI) {
        return (com.airbnb.lottie.HicDZW) lx1jI.getValue();
    }

    public static final Unit gPR8wSDL(C5n1dZn c5n1dZn) {
        if (!Intrinsics.areEqual(c5n1dZn.nXpFZpm().getValue(), c5n1dZn.bglEEIR().getListeningLocalizedText())) {
            Pc.GU39Hcg gU39Hcg = c5n1dZn.voiceRecognition;
            if (gU39Hcg != null) {
                gU39Hcg.eszJ2B0a();
            }
            c5n1dZn.micIconClicked = true;
            c5n1dZn.voiceState.setValue(N5eB4Pb.RESULT_FOUND);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String hmKWj3() {
        return (String) this.verticalName.getValue();
    }

    public static final Unit iQdQxA(C5n1dZn c5n1dZn, androidx.compose.ui.JQAVH jqavh, int i10, float f10, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        c5n1dZn.aDAs2Wj(jqavh, i10, f10, i11, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    public static final Unit k5jtefQd(C5n1dZn c5n1dZn, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        c5n1dZn.bPMWP(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit kNsovV(C5n1dZn c5n1dZn) {
        c5n1dZn.dismiss();
        c5n1dZn.k3ZBqHt3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String lJbmTkk() {
        return (String) this.screenName.getValue();
    }

    public static final Unit nixfT0(C5n1dZn c5n1dZn, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        c5n1dZn.bbm3Ae8Q(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final androidx.compose.runtime.FjjWA4N oUtADv(C5n1dZn c5n1dZn) {
        return androidx.compose.runtime.AWBQ0Hz.ivfTYNl(c5n1dZn.bglEEIR().getUseKeyboardLocalizedText(), null, 2, null);
    }

    public static final PaytmVoiceSearchConfiguration ot8ywK(C5n1dZn c5n1dZn) {
        PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration;
        Bundle arguments = c5n1dZn.getArguments();
        return (arguments == null || (paytmVoiceSearchConfiguration = (PaytmVoiceSearchConfiguration) arguments.getParcelable("voice_search_data")) == null) ? new PaytmVoiceSearchConfiguration(null, null, null, null, null, null, null, 0, 255, null) : paytmVoiceSearchConfiguration;
    }

    public static final androidx.compose.runtime.FjjWA4N pI1P8L2(C5n1dZn c5n1dZn) {
        return androidx.compose.runtime.AWBQ0Hz.ivfTYNl(c5n1dZn.bglEEIR().getListeningLocalizedText(), null, 2, null);
    }

    public static final androidx.compose.runtime.FjjWA4N qi41xwp(C5n1dZn c5n1dZn) {
        return androidx.compose.runtime.AWBQ0Hz.ivfTYNl(c5n1dZn.bglEEIR().getTrySayingLocalizedText() + " " + c5n1dZn.bglEEIR().getSuggestionLocalizedText(), null, 2, null);
    }

    public static final String qxaeMne0(C5n1dZn c5n1dZn) {
        String string;
        Bundle arguments = c5n1dZn.getArguments();
        return (arguments == null || (string = arguments.getString("verticalName")) == null) ? "" : string;
    }

    public static final Unit rVUZ0kT(C5n1dZn c5n1dZn) {
        c5n1dZn.voiceState.setValue(N5eB4Pb.LISTENING);
        Tc.RFQ3AA8.MY3jR.aXYSYCVY(Tc.RFQ3AA8.eszJ2B0a, "voice_search", "listening_screen_input_reset", null, null, c5n1dZn.lJbmTkk(), c5n1dZn.hmKWj3(), null, null, 204, null);
        return Unit.INSTANCE;
    }

    public static final Unit ujRx4Hw0(float f10, androidx.compose.ui.graphics.drawscope.XbU7b Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        androidx.compose.ui.graphics.drawscope.XbU7b.k1RnCK1W(Canvas, androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(Oc.MY3jR.zDWsfFRp()), androidx.compose.ui.graphics.ANa7XE.rjljd6i(Oc.MY3jR.zDWsfFRp())}), fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K(), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a()), fu36n3.VVpVRy.dUI84(Canvas.eszJ2B0a())), 0, 8, null), f10 / 2, Canvas.gGesuy64(), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    public static final Unit verQq(C5n1dZn c5n1dZn, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        c5n1dZn.oTNo2(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final com.airbnb.lottie.HicDZW wfoNLtWI(com.airbnb.lottie.compose.Lx1jI lx1jI) {
        return (com.airbnb.lottie.HicDZW) lx1jI.getValue();
    }

    public static final String ydWkWRd(C5n1dZn c5n1dZn) {
        String string;
        Bundle arguments = c5n1dZn.getArguments();
        return (arguments == null || (string = arguments.getString("screenName")) == null) ? "" : string;
    }

    public static final Unit yuVF0a(C5n1dZn c5n1dZn, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        c5n1dZn.zqnm7T(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean zHXKq7(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public final void aDAs2Wj(final androidx.compose.ui.JQAVH jqavh, int i10, float f10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        float f11;
        int i17;
        int i18;
        int i19;
        int i20;
        float f12;
        int i21;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        float f13;
        final int i22;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1380229648);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i13 & 2) == 0) {
            if ((i12 & 48) == 0) {
                i15 = i10;
                i14 |= sFMiYaMK94T.n84TFkA9(i15) ? 32 : 16;
            }
            i16 = i13 & 4;
            if (i16 != 0) {
                if ((i12 & 384) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i17 = 256;
                    } else {
                        i17 = 128;
                    }
                    i14 |= i17;
                }
                i18 = i13 & 8;
                if (i18 != 0) {
                    if ((i12 & 3072) == 0) {
                        i19 = i11;
                        if (sFMiYaMK94T.n84TFkA9(i19)) {
                            i20 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i20 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i14 |= i20;
                    }
                    if ((i14 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i16 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i18 != 0) {
                            i21 = Integer.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                        }
                        sFMiYaMK94T.rJCQt16(-1052155895);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYa2 = sFMiYaMK94T;
                        com.airbnb.lottie.HicDZW hicDZWWfoNLtWI = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                        androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                        boolean zZHXKq7 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                        int i23 = i14 << 9;
                        int i24 = i21;
                        f13 = f12;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI, jqavhIvfTYNl, zZHXKq7, false, null, f13, i24, false, false, false, null, false, false, null, rfq3aa8IvfTYNl, lx1jIEszJ2B0a, false, false, null, false, null, sFMiYa2, (458752 & i23) | 3072 | (i23 & 3670016), 221184, 0, 2047888);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i22 = i24;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        f13 = f11;
                        i22 = i19;
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final int i25 = i15;
                        final float f14 = f13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i25, f14, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i14 |= 3072;
                i19 = i11;
                if ((i14 & 1171) == 1170) {
                    if (i16 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i18 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                    }
                    sFMiYaMK94T.rJCQt16(-1052155895);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    com.airbnb.lottie.HicDZW hicDZWWfoNLtWI2 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                    androidx.compose.ui.JQAVH jqavhIvfTYNl2 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                    androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a2 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    boolean zZHXKq8 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                    int i26 = i14 << 9;
                    int i27 = i21;
                    f13 = f12;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI2, jqavhIvfTYNl2, zZHXKq8, false, null, f13, i27, false, false, false, null, false, false, null, rfq3aa8IvfTYNl2, lx1jIEszJ2B0a2, false, false, null, false, null, sFMiYa2, (458752 & i26) | 3072 | (i26 & 3670016), 221184, 0, 2047888);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i22 = i27;
                } else {
                    if (i16 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i18 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                    }
                    sFMiYaMK94T.rJCQt16(-1052155895);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    com.airbnb.lottie.HicDZW hicDZWWfoNLtWI3 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                    androidx.compose.ui.JQAVH jqavhIvfTYNl3 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                    androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a3 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    boolean zZHXKq9 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                    int i28 = i14 << 9;
                    int i29 = i21;
                    f13 = f12;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI3, jqavhIvfTYNl3, zZHXKq9, false, null, f13, i29, false, false, false, null, false, false, null, rfq3aa8IvfTYNl3, lx1jIEszJ2B0a3, false, false, null, false, null, sFMiYa2, (458752 & i28) | 3072 | (i28 & 3670016), 221184, 0, 2047888);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i22 = i29;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final int i210 = i15;
                    final float f15 = f13;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i210, f15, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 384;
            f11 = f10;
            i18 = i13 & 8;
            if (i18 != 0) {
                if ((i12 & 3072) == 0) {
                    i19 = i11;
                    if (sFMiYaMK94T.n84TFkA9(i19)) {
                        i20 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i20 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i14 |= i20;
                }
                if ((i14 & 1171) == 1170) {
                    if (i16 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i18 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                    }
                    sFMiYaMK94T.rJCQt16(-1052155895);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    com.airbnb.lottie.HicDZW hicDZWWfoNLtWI4 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                    androidx.compose.ui.JQAVH jqavhIvfTYNl4 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                    androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a4 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    boolean zZHXKq10 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                    int i211 = i14 << 9;
                    int i212 = i21;
                    f13 = f12;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI4, jqavhIvfTYNl4, zZHXKq10, false, null, f13, i212, false, false, false, null, false, false, null, rfq3aa8IvfTYNl4, lx1jIEszJ2B0a4, false, false, null, false, null, sFMiYa2, (458752 & i211) | 3072 | (i211 & 3670016), 221184, 0, 2047888);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i22 = i212;
                } else {
                    if (i16 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i18 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                    }
                    sFMiYaMK94T.rJCQt16(-1052155895);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    com.airbnb.lottie.HicDZW hicDZWWfoNLtWI5 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                    androidx.compose.ui.JQAVH jqavhIvfTYNl5 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                    androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a5 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    boolean zZHXKq11 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                    int i213 = i14 << 9;
                    int i214 = i21;
                    f13 = f12;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI5, jqavhIvfTYNl5, zZHXKq11, false, null, f13, i214, false, false, false, null, false, false, null, rfq3aa8IvfTYNl5, lx1jIEszJ2B0a5, false, false, null, false, null, sFMiYa2, (458752 & i213) | 3072 | (i213 & 3670016), 221184, 0, 2047888);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i22 = i214;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final int i215 = i15;
                    final float f16 = f13;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i215, f16, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 3072;
            i19 = i11;
            if ((i14 & 1171) == 1170) {
                if (i16 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i18 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                }
                sFMiYaMK94T.rJCQt16(-1052155895);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                com.airbnb.lottie.HicDZW hicDZWWfoNLtWI6 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                androidx.compose.ui.JQAVH jqavhIvfTYNl6 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a6 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                boolean zZHXKq12 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                int i216 = i14 << 9;
                int i217 = i21;
                f13 = f12;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI6, jqavhIvfTYNl6, zZHXKq12, false, null, f13, i217, false, false, false, null, false, false, null, rfq3aa8IvfTYNl6, lx1jIEszJ2B0a6, false, false, null, false, null, sFMiYa2, (458752 & i216) | 3072 | (i216 & 3670016), 221184, 0, 2047888);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i22 = i217;
            } else {
                if (i16 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i18 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                }
                sFMiYaMK94T.rJCQt16(-1052155895);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                com.airbnb.lottie.HicDZW hicDZWWfoNLtWI7 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                androidx.compose.ui.JQAVH jqavhIvfTYNl7 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a7 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                boolean zZHXKq13 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                int i218 = i14 << 9;
                int i219 = i21;
                f13 = f12;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI7, jqavhIvfTYNl7, zZHXKq13, false, null, f13, i219, false, false, false, null, false, false, null, rfq3aa8IvfTYNl7, lx1jIEszJ2B0a7, false, false, null, false, null, sFMiYa2, (458752 & i218) | 3072 | (i218 & 3670016), 221184, 0, 2047888);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i22 = i219;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final int i2110 = i15;
                final float f17 = f13;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i2110, f17, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 48;
        i15 = i10;
        i16 = i13 & 4;
        if (i16 != 0) {
            if ((i12 & 384) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i14 |= i17;
            }
            i18 = i13 & 8;
            if (i18 != 0) {
                if ((i12 & 3072) == 0) {
                    i19 = i11;
                    if (sFMiYaMK94T.n84TFkA9(i19)) {
                        i20 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i20 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i14 |= i20;
                }
                if ((i14 & 1171) == 1170) {
                    if (i16 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i18 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                    }
                    sFMiYaMK94T.rJCQt16(-1052155895);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    com.airbnb.lottie.HicDZW hicDZWWfoNLtWI8 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                    androidx.compose.ui.JQAVH jqavhIvfTYNl8 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                    androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a8 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    boolean zZHXKq14 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                    int i2111 = i14 << 9;
                    int i2112 = i21;
                    f13 = f12;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI8, jqavhIvfTYNl8, zZHXKq14, false, null, f13, i2112, false, false, false, null, false, false, null, rfq3aa8IvfTYNl8, lx1jIEszJ2B0a8, false, false, null, false, null, sFMiYa2, (458752 & i2111) | 3072 | (i2111 & 3670016), 221184, 0, 2047888);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i22 = i2112;
                } else {
                    if (i16 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i18 != 0) {
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                    }
                    sFMiYaMK94T.rJCQt16(-1052155895);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    com.airbnb.lottie.HicDZW hicDZWWfoNLtWI9 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                    androidx.compose.ui.JQAVH jqavhIvfTYNl9 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                    androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a9 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                    boolean zZHXKq15 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                    int i2113 = i14 << 9;
                    int i2114 = i21;
                    f13 = f12;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI9, jqavhIvfTYNl9, zZHXKq15, false, null, f13, i2114, false, false, false, null, false, false, null, rfq3aa8IvfTYNl9, lx1jIEszJ2B0a9, false, false, null, false, null, sFMiYa2, (458752 & i2113) | 3072 | (i2113 & 3670016), 221184, 0, 2047888);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i22 = i2114;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final int i2115 = i15;
                    final float f18 = f13;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i2115, f18, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 3072;
            i19 = i11;
            if ((i14 & 1171) == 1170) {
                if (i16 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i18 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                }
                sFMiYaMK94T.rJCQt16(-1052155895);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                com.airbnb.lottie.HicDZW hicDZWWfoNLtWI10 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                androidx.compose.ui.JQAVH jqavhIvfTYNl10 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a10 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl10 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                boolean zZHXKq16 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                int i2116 = i14 << 9;
                int i2117 = i21;
                f13 = f12;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI10, jqavhIvfTYNl10, zZHXKq16, false, null, f13, i2117, false, false, false, null, false, false, null, rfq3aa8IvfTYNl10, lx1jIEszJ2B0a10, false, false, null, false, null, sFMiYa2, (458752 & i2116) | 3072 | (i2116 & 3670016), 221184, 0, 2047888);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i22 = i2117;
            } else {
                if (i16 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i18 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                }
                sFMiYaMK94T.rJCQt16(-1052155895);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                com.airbnb.lottie.HicDZW hicDZWWfoNLtWI11 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                androidx.compose.ui.JQAVH jqavhIvfTYNl11 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a11 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                boolean zZHXKq17 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                int i2118 = i14 << 9;
                int i2119 = i21;
                f13 = f12;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI11, jqavhIvfTYNl11, zZHXKq17, false, null, f13, i2119, false, false, false, null, false, false, null, rfq3aa8IvfTYNl11, lx1jIEszJ2B0a11, false, false, null, false, null, sFMiYa2, (458752 & i2118) | 3072 | (i2118 & 3670016), 221184, 0, 2047888);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i22 = i2119;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final int i21110 = i15;
                final float f19 = f13;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i21110, f19, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 384;
        f11 = f10;
        i18 = i13 & 8;
        if (i18 != 0) {
            if ((i12 & 3072) == 0) {
                i19 = i11;
                if (sFMiYaMK94T.n84TFkA9(i19)) {
                    i20 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i20 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i14 |= i20;
            }
            if ((i14 & 1171) == 1170) {
                if (i16 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i18 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                }
                sFMiYaMK94T.rJCQt16(-1052155895);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                com.airbnb.lottie.HicDZW hicDZWWfoNLtWI12 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                androidx.compose.ui.JQAVH jqavhIvfTYNl12 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a12 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl12 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                boolean zZHXKq18 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                int i21111 = i14 << 9;
                int i21112 = i21;
                f13 = f12;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI12, jqavhIvfTYNl12, zZHXKq18, false, null, f13, i21112, false, false, false, null, false, false, null, rfq3aa8IvfTYNl12, lx1jIEszJ2B0a12, false, false, null, false, null, sFMiYa2, (458752 & i21111) | 3072 | (i21111 & 3670016), 221184, 0, 2047888);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i22 = i21112;
            } else {
                if (i16 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i18 != 0) {
                    i21 = Integer.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
                }
                sFMiYaMK94T.rJCQt16(-1052155895);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                com.airbnb.lottie.HicDZW hicDZWWfoNLtWI13 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
                androidx.compose.ui.JQAVH jqavhIvfTYNl13 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a13 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                boolean zZHXKq19 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
                int i21113 = i14 << 9;
                int i21114 = i21;
                f13 = f12;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI13, jqavhIvfTYNl13, zZHXKq19, false, null, f13, i21114, false, false, false, null, false, false, null, rfq3aa8IvfTYNl13, lx1jIEszJ2B0a13, false, false, null, false, null, sFMiYa2, (458752 & i21113) | 3072 | (i21113 & 3670016), 221184, 0, 2047888);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i22 = i21114;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final int i21115 = i15;
                final float f110 = f13;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i21115, f110, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 3072;
        i19 = i11;
        if ((i14 & 1171) == 1170) {
            if (i16 != 0) {
                f12 = 1.0f;
            } else {
                f12 = f11;
            }
            if (i18 != 0) {
                i21 = Integer.MAX_VALUE;
            } else {
                i21 = i19;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
            }
            sFMiYaMK94T.rJCQt16(-1052155895);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            com.airbnb.lottie.HicDZW hicDZWWfoNLtWI14 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
            androidx.compose.ui.JQAVH jqavhIvfTYNl14 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
            androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a14 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
            boolean zZHXKq110 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
            int i21116 = i14 << 9;
            int i21117 = i21;
            f13 = f12;
            com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI14, jqavhIvfTYNl14, zZHXKq110, false, null, f13, i21117, false, false, false, null, false, false, null, rfq3aa8IvfTYNl14, lx1jIEszJ2B0a14, false, false, null, false, null, sFMiYa2, (458752 & i21116) | 3072 | (i21116 & 3670016), 221184, 0, 2047888);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i22 = i21117;
        } else {
            if (i16 != 0) {
                f12 = 1.0f;
            } else {
                f12 = f11;
            }
            if (i18 != 0) {
                i21 = Integer.MAX_VALUE;
            } else {
                i21 = i19;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1380229648, i14, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LoaderAnimation (PaytmVoiceSearchBottomSheetFragment.kt:510)");
            }
            sFMiYaMK94T.rJCQt16(-1052155895);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            com.airbnb.lottie.HicDZW hicDZWWfoNLtWI15 = wfoNLtWI(com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.RFQ3AA8.aXYSYCVY(i15)), null, null, null, null, null, sFMiYaMK94T, 0, 62));
            androidx.compose.ui.JQAVH jqavhIvfTYNl15 = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(jqavh);
            androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a15 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl15 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
            boolean zZHXKq111 = zHXKq7((androidx.compose.runtime.FjjWA4N) objSgXstV);
            int i21118 = i14 << 9;
            int i21119 = i21;
            f13 = f12;
            com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(hicDZWWfoNLtWI15, jqavhIvfTYNl15, zZHXKq111, false, null, f13, i21119, false, false, false, null, false, false, null, rfq3aa8IvfTYNl15, lx1jIEszJ2B0a15, false, false, null, false, null, sFMiYa2, (458752 & i21118) | 3072 | (i21118 & 3670016), 221184, 0, 2047888);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i22 = i21119;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final int i211110 = i15;
            final float f111 = f13;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JWMyM
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5n1dZn.iQdQxA(this.njNibPNp, jqavh, i211110, f111, i22, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void ag50RLn1() {
        String str = this.micIconClicked ? "tap" : "auto";
        Tc.RFQ3AA8.MY3jR.aXYSYCVY(Tc.RFQ3AA8.eszJ2B0a, "voice_search", "listening_screen_user_input_done", null, CollectionsKt.arrayListOf(str), lJbmTkk(), hmKWj3(), null, (String) nXpFZpm().getValue(), 68, null);
    }

    public final void bPMWP(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1243564513);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1243564513, i11, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.ButtonTryAgain (PaytmVoiceSearchBottomSheetFragment.kt:421)");
            }
            String tryAgainLocalizedText = bglEEIR().getTryAgainLocalizedText();
            long jDUI84 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
            long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(12);
            androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, mY3jR2.dUI84(), false, 2, null), Oc.MY3jR.osx7Pl0E(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(96)));
            sFMiYaMK94T.rJCQt16(1700019227);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1700021426);
            boolean zANB31q = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.design.element.H2DWl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5n1dZn.rVUZ0kT(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            float f10 = 8;
            float f11 = 16;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(tryAgainLocalizedText, androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K, vVpVRy, null, false, null, null, (Function0) objSgXstV2, 28, null), mY3jR2.rjljd6i(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10)), jDUI84, jRjljd6i, null, null, rNKsLmdZDWsfFRp, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0, 130992);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.JjvEnYw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5n1dZn.k5jtefQd(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void bbm3Ae8Q(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-323447822);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-323447822, i11, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.ResultFoundUI (PaytmVoiceSearchBottomSheetFragment.kt:381)");
            }
            jqavh2 = jqavh;
            aDAs2Wj(jqavh2, Kc.HicDZW.complete, 0.7f, 1, sFMiYaMK94T, (i11 & 14) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD | ((i11 << 9) & 57344), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.BB13E1gA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5n1dZn.nixfT0(this.njNibPNp, jqavh2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final PaytmVoiceSearchConfiguration bglEEIR() {
        return (PaytmVoiceSearchConfiguration) this.voiceSearchConfig.getValue();
    }

    public final void gqSXcI() {
        jMuFaJ().setValue(bglEEIR().getTrySayingLocalizedText() + " " + bglEEIR().getSuggestionLocalizedText());
        nXpFZpm().setValue(bglEEIR().getListeningLocalizedText());
        yCg4C59z().setValue(bglEEIR().getUseKeyboardLocalizedText());
        Pc.GU39Hcg gU39Hcg = this.voiceRecognition;
        if (gU39Hcg != null) {
            gU39Hcg.rjljd6i();
        }
    }

    public final void hYBrF(Context context) {
        this.voiceRecognition = new RFQ3AA8(context, this, bglEEIR().getSpeechInputCompleteSilenceLength());
        this.voiceState.setValue(N5eB4Pb.LISTENING);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0189  */
    /* JADX WARN: Code duplicated, block: B:105:0x0190  */
    /* JADX WARN: Code duplicated, block: B:107:0x0198  */
    /* JADX WARN: Code duplicated, block: B:110:0x0216  */
    /* JADX WARN: Code duplicated, block: B:114:0x0223  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0132  */
    /* JADX WARN: Code duplicated, block: B:96:0x0151  */
    /* JADX WARN: Code duplicated, block: B:98:0x015f  */
    public final void ii763sXT(final String animationFileName, final androidx.compose.ui.JQAVH modifier, float f10, float f11, float f12, int i10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        final float f13;
        int i14;
        float f14;
        int i15;
        int i16;
        float f15;
        int i17;
        int i18;
        int i19;
        int i20;
        float f16;
        float f17;
        int i21;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        boolean z10;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final float f18;
        final float f19;
        final float f20;
        final int i22;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(animationFileName, "animationFileName");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1814182501);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(animationFileName) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(modifier) ? 32 : 16;
        }
        int i23 = i12 & 4;
        if (i23 == 0) {
            if ((i11 & 384) == 0) {
                f13 = f10;
                i13 |= sFMiYaMK94T.oyaOvpOs(f13) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    f14 = f11;
                    if (sFMiYaMK94T.oyaOvpOs(f14)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                i16 = i12 & 16;
                if (i16 != 0) {
                    if ((i11 & 24576) == 0) {
                        f15 = f12;
                        if (sFMiYaMK94T.oyaOvpOs(f15)) {
                            i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i17 = 8192;
                        }
                        i13 |= i17;
                    }
                    i18 = i12 & 32;
                    if (i18 != 0) {
                        if ((196608 & i11) == 0) {
                            i19 = i10;
                            if (sFMiYaMK94T.n84TFkA9(i19)) {
                                i20 = 131072;
                            } else {
                                i20 = 65536;
                            }
                            i13 |= i20;
                        }
                        if ((74899 & i13) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                            if (i23 != 0) {
                                f13 = 240.0f;
                            }
                            if (i14 != 0) {
                                f16 = 60.0f;
                            } else {
                                f16 = f14;
                            }
                            if (i16 != 0) {
                                f17 = 1.0f;
                            } else {
                                f17 = f15;
                            }
                            if (i18 != 0) {
                                i21 = IntCompanionObject.MAX_VALUE;
                            } else {
                                i21 = i19;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                            }
                            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR.ivfTYNl(modifier), 0.0f, 1, null);
                            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                            function2AXYSYCVY = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
                            sFMiYaMK94T.rJCQt16(-389591151);
                            z10 = (i13 & 896) == 256;
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E3, (Function1) objSgXstV, sFMiYaMK94T, 6);
                            com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                            sFMiYa2 = sFMiYaMK94T;
                            float f21 = f17;
                            int i24 = i21;
                            com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA), bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR2.ivfTYNl()), false, false, null, f21, i24, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                            sFMiYa2.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            f18 = f16;
                            f19 = f13;
                            f20 = f21;
                            i22 = i24;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            f19 = f13;
                            f18 = f14;
                            f20 = f15;
                            i22 = i19;
                            sFMiYa2 = sFMiYaMK94T;
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 196608;
                    i19 = i10;
                    if ((74899 & i13) == 74898) {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR5.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E4);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR6.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR6.dUI84());
                        function2AXYSYCVY = mY3jR6.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E6, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA2 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f22 = f17;
                        int i25 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA2), bv3FS2.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR5.ivfTYNl()), false, false, null, f22, i25, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f22;
                        i22 = i25;
                    } else {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR7.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR8.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E7);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR9.eszJ2B0a();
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR9.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR9.dUI84());
                        function2AXYSYCVY = mY3jR9.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR9.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR7, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E9, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA3 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f23 = f17;
                        int i26 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA3), bv3FS3.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR8.ivfTYNl()), false, false, null, f23, i26, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f23;
                        i22 = i26;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 24576;
                f15 = f12;
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        i19 = i10;
                        if (sFMiYaMK94T.n84TFkA9(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i13 |= i20;
                    }
                    if ((74899 & i13) == 74898) {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR10.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E10);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR12.eszJ2B0a();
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR12.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR12.dUI84());
                        function2AXYSYCVY = mY3jR12.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR12.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR10, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E12, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA4 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f24 = f17;
                        int i27 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA4), bv3FS4.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR11.ivfTYNl()), false, false, null, f24, i27, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f24;
                        i22 = i27;
                    } else {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR13.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR14.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E13);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR15.eszJ2B0a();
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR15.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR15.dUI84());
                        function2AXYSYCVY = mY3jR15.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR15.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR13, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E15, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA5 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f25 = f17;
                        int i28 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA5), bv3FS5.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR13, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR14.ivfTYNl()), false, false, null, f25, i28, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f25;
                        i22 = i28;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 196608;
                i19 = i10;
                if ((74899 & i13) == 74898) {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR16.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR17.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E16);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR18.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR18.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR18.dUI84());
                    function2AXYSYCVY = mY3jR18.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR18.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR16, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E18, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA6 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f26 = f17;
                    int i29 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA6), bv3FS6.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR16, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR17.ivfTYNl()), false, false, null, f26, i29, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f26;
                    i22 = i29;
                } else {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR19 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR19.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR110.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E19);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR111.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR111.dUI84());
                    function2AXYSYCVY = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E110, mY3jR111.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR19, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E111, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA7 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f27 = f17;
                    int i210 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA7), bv3FS7.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR19, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR110.ivfTYNl()), false, false, null, f27, i210, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f27;
                    i22 = i210;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            f14 = f11;
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    f15 = f12;
                    if (sFMiYaMK94T.oyaOvpOs(f15)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        i19 = i10;
                        if (sFMiYaMK94T.n84TFkA9(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i13 |= i20;
                    }
                    if ((74899 & i13) == 74898) {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR112.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR113.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E112);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR114.eszJ2B0a();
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn8, mY3jR114.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR114.dUI84());
                        function2AXYSYCVY = mY3jR114.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E113, mY3jR114.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR112, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E114, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA8 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f28 = f17;
                        int i211 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA8), bv3FS8.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR112, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR113.ivfTYNl()), false, false, null, f28, i211, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f28;
                        i22 = i211;
                    } else {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR115 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR115.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR116.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E115);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR117.eszJ2B0a();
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR117.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR117.dUI84());
                        function2AXYSYCVY = mY3jR117.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E116, mY3jR117.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR115, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E117, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA9 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f29 = f17;
                        int i212 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA9), bv3FS9.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR115, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR116.ivfTYNl()), false, false, null, f29, i212, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f29;
                        i22 = i212;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 196608;
                i19 = i10;
                if ((74899 & i13) == 74898) {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR118.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR119.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E118);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1110.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn10, mY3jR1110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR1110.dUI84());
                    function2AXYSYCVY = mY3jR1110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR1110.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1110 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR118, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1110, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA10 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f210 = f17;
                    int i213 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA10), bv3FS10.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR118, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR119.ivfTYNl()), false, false, null, f210, i213, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f210;
                    i22 = i213;
                } else {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1111 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1112.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E1111);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1113.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11, mY3jR1113.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR1113.dUI84());
                    function2AXYSYCVY = mY3jR1113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1112, mY3jR1113.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1113 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1113, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA11 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f211 = f17;
                    int i214 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA11), bv3FS11.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR1111, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR1112.ivfTYNl()), false, false, null, f211, i214, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f211;
                    i22 = i214;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            f15 = f12;
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    i19 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i19)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i13 |= i20;
                }
                if ((74899 & i13) == 74898) {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1114 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1114.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1115.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E1114);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1116.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn12, mY3jR1116.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR1116.dUI84());
                    function2AXYSYCVY = mY3jR1116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1115, mY3jR1116.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1116 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1114, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1116, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA12 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f212 = f17;
                    int i215 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA12), bv3FS12.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR1114, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR1115.ivfTYNl()), false, false, null, f212, i215, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f212;
                    i22 = i215;
                } else {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1117 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1117 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1117.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1118 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1118.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E1117);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1119.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR1119.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR1119.dUI84());
                    function2AXYSYCVY = mY3jR1119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1118, mY3jR1119.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1119 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1117, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1119, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA13 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f213 = f17;
                    int i216 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA13), bv3FS13.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR1117, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR1118.ivfTYNl()), false, false, null, f213, i216, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f213;
                    i22 = i216;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 196608;
            i19 = i10;
            if ((74899 & i13) == 74898) {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR11110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11110 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11110.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11110);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11112.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn14, mY3jR11112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR11112.dUI84());
                function2AXYSYCVY = mY3jR11112.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111, mY3jR11112.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11112 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11110, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E11112, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA14 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f214 = f17;
                int i217 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA14), bv3FS14.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11110, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR11111.ivfTYNl()), false, false, null, f214, i217, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f214;
                i22 = i217;
            } else {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR11113 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11113 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11113.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11114 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11114.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11113);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11115.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn15, mY3jR11115.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR11115.dUI84());
                function2AXYSYCVY = mY3jR11115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11114, mY3jR11115.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11115 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11113, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E11115, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA15 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f215 = f17;
                int i218 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA15), bv3FS15.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11113, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR11114.ivfTYNl()), false, false, null, f215, i218, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f215;
                i22 = i218;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        f13 = f10;
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i11 & 3072) == 0) {
                f14 = f11;
                if (sFMiYaMK94T.oyaOvpOs(f14)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    f15 = f12;
                    if (sFMiYaMK94T.oyaOvpOs(f15)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        i19 = i10;
                        if (sFMiYaMK94T.n84TFkA9(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i13 |= i20;
                    }
                    if ((74899 & i13) == 74898) {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR11116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E11116 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11116.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn16 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11117.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E11117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11116);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR11118.eszJ2B0a();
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn16, mY3jR11118.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp16, mY3jR11118.dUI84());
                        function2AXYSYCVY = mY3jR11118.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11117, mY3jR11118.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS16 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E11118 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11116, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E11118, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA16 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f216 = f17;
                        int i219 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA16), bv3FS16.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11116, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR11117.ivfTYNl()), false, false, null, f216, i219, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f216;
                        i22 = i219;
                    } else {
                        if (i23 != 0) {
                            f13 = 240.0f;
                        }
                        if (i14 != 0) {
                            f16 = 60.0f;
                        } else {
                            f16 = f14;
                        }
                        if (i16 != 0) {
                            f17 = 1.0f;
                        } else {
                            f17 = f15;
                        }
                        if (i18 != 0) {
                            i21 = IntCompanionObject.MAX_VALUE;
                        } else {
                            i21 = i19;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR11119 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E11119 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11119.ivfTYNl(modifier), 0.0f, 1, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn17 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111110.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11119);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR111111.eszJ2B0a();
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn17, mY3jR111111.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR111111.dUI84());
                        function2AXYSYCVY = mY3jR111111.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111110, mY3jR111111.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS17 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11119, 0.0f, 1, null);
                        sFMiYaMK94T.rJCQt16(-389591151);
                        if ((i13 & 896) == 256) {
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z10) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E111111, (Function1) objSgXstV, sFMiYaMK94T, 6);
                        com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA17 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                        sFMiYa2 = sFMiYaMK94T;
                        float f217 = f17;
                        int i2110 = i21;
                        com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA17), bv3FS17.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11119, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111110.ivfTYNl()), false, false, null, f217, i2110, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f18 = f16;
                        f19 = f13;
                        f20 = f217;
                        i22 = i2110;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 196608;
                i19 = i10;
                if ((74899 & i13) == 74898) {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111112 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111112.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn18 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111113.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E111112);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111114.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn18, mY3jR111114.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp18, mY3jR111114.dUI84());
                    function2AXYSYCVY = mY3jR111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111113, mY3jR111114.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS18 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111114 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111112, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E111114, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA18 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f218 = f17;
                    int i2111 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA18), bv3FS18.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR111112, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111113.ivfTYNl()), false, false, null, f218, i2111, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f218;
                    i22 = i2111;
                } else {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111115 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111115 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111115.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn19 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111116.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E111115);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111117.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn19, mY3jR111117.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR111117.dUI84());
                    function2AXYSYCVY = mY3jR111117.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111116, mY3jR111117.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS19 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111117 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111115, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E111117, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA19 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f219 = f17;
                    int i2112 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA19), bv3FS19.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR111115, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111116.ivfTYNl()), false, false, null, f219, i2112, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f219;
                    i22 = i2112;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            f15 = f12;
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    i19 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i19)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i13 |= i20;
                }
                if ((74899 & i13) == 74898) {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111118 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111118.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111119.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E111118);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1111110.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn110, mY3jR1111110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp110, mY3jR1111110.dUI84());
                    function2AXYSYCVY = mY3jR1111110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111119, mY3jR1111110.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111110 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111118, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1111110, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA110 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f2110 = f17;
                    int i2113 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA110), bv3FS110.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR111118, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111119.ivfTYNl()), false, false, null, f2110, i2113, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f2110;
                    i22 = i2113;
                } else {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1111111 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111111.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111112.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E1111111);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1111113.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn111, mY3jR1111113.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR1111113.dUI84());
                    function2AXYSYCVY = mY3jR1111113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111112, mY3jR1111113.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111113 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111111, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1111113, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA111 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f2111 = f17;
                    int i2114 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA111), bv3FS111.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR1111111, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR1111112.ivfTYNl()), false, false, null, f2111, i2114, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f2111;
                    i22 = i2114;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 196608;
            i19 = i10;
            if ((74899 & i13) == 74898) {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR1111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111114 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111114.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111115.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E1111114);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111116.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn112, mY3jR1111116.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp112, mY3jR1111116.dUI84());
                function2AXYSYCVY = mY3jR1111116.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111115, mY3jR1111116.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS112 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111116 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111114, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1111116, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA112 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f2112 = f17;
                int i2115 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA112), bv3FS112.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR1111114, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR1111115.ivfTYNl()), false, false, null, f2112, i2115, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f2112;
                i22 = i2115;
            } else {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR1111117 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111117 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111117.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111118 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111118.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E1111117);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111119.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn113, mY3jR1111119.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp113, mY3jR1111119.dUI84());
                function2AXYSYCVY = mY3jR1111119.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111118, mY3jR1111119.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS113 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111119 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111117, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1111119, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA113 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f2113 = f17;
                int i2116 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA113), bv3FS113.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR1111117, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR1111118.ivfTYNl()), false, false, null, f2113, i2116, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f2113;
                i22 = i2116;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        f14 = f11;
        i16 = i12 & 16;
        if (i16 != 0) {
            if ((i11 & 24576) == 0) {
                f15 = f12;
                if (sFMiYaMK94T.oyaOvpOs(f15)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i13 |= i17;
            }
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    i19 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i19)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i13 |= i20;
                }
                if ((74899 & i13) == 74898) {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111110 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111110.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111111.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11111110);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111112.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn114, mY3jR11111112.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp114, mY3jR11111112.dUI84());
                    function2AXYSYCVY = mY3jR11111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111111, mY3jR11111112.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS114 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111112 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111110, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E11111112, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA114 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f2114 = f17;
                    int i2117 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA114), bv3FS114.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11111110, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR11111111.ivfTYNl()), false, false, null, f2114, i2117, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f2114;
                    i22 = i2117;
                } else {
                    if (i23 != 0) {
                        f13 = 240.0f;
                    }
                    if (i14 != 0) {
                        f16 = 60.0f;
                    } else {
                        f16 = f14;
                    }
                    if (i16 != 0) {
                        f17 = 1.0f;
                    } else {
                        f17 = f15;
                    }
                    if (i18 != 0) {
                        i21 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i21 = i19;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11111113 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111113 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111113.ivfTYNl(modifier), 0.0f, 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111114 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111114.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11111113);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111115.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn115, mY3jR11111115.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR11111115.dUI84());
                    function2AXYSYCVY = mY3jR11111115.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111114, mY3jR11111115.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS115 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111115 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111113, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(-389591151);
                    if ((i13 & 896) == 256) {
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E11111115, (Function1) objSgXstV, sFMiYaMK94T, 6);
                    com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA115 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                    sFMiYa2 = sFMiYaMK94T;
                    float f2115 = f17;
                    int i2118 = i21;
                    com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA115), bv3FS115.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11111113, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR11111114.ivfTYNl()), false, false, null, f2115, i2118, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f18 = f16;
                    f19 = f13;
                    f20 = f2115;
                    i22 = i2118;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 196608;
            i19 = i10;
            if ((74899 & i13) == 74898) {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR11111116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111116 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111116.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111117.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11111116);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11111118.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn116, mY3jR11111118.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp116, mY3jR11111118.dUI84());
                function2AXYSYCVY = mY3jR11111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111117, mY3jR11111118.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS116 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111118 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111116, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E11111118, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA116 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f2116 = f17;
                int i2119 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA116), bv3FS116.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11111116, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR11111117.ivfTYNl()), false, false, null, f2116, i2119, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f2116;
                i22 = i2119;
            } else {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR11111119 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111119 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111119.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111110.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E11111119);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111111.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn117, mY3jR111111111.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp117, mY3jR111111111.dUI84());
                function2AXYSYCVY = mY3jR111111111.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111111110, mY3jR111111111.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS117 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111111 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR11111119, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E111111111, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA117 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f2117 = f17;
                int i21110 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA117), bv3FS117.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR11111119, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111111110.ivfTYNl()), false, false, null, f2117, i21110, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f2117;
                i22 = i21110;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 24576;
        f15 = f12;
        i18 = i12 & 32;
        if (i18 != 0) {
            if ((196608 & i11) == 0) {
                i19 = i10;
                if (sFMiYaMK94T.n84TFkA9(i19)) {
                    i20 = 131072;
                } else {
                    i20 = 65536;
                }
                i13 |= i20;
            }
            if ((74899 & i13) == 74898) {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111112 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111111112.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111113.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E111111112);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111114.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn118, mY3jR111111114.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp118, mY3jR111111114.dUI84());
                function2AXYSYCVY = mY3jR111111114.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111111113, mY3jR111111114.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS118 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111114 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111111112, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E111111114, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA118 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f2118 = f17;
                int i21111 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA118), bv3FS118.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR111111112, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111111113.ivfTYNl()), false, false, null, f2118, i21111, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f2118;
                i22 = i21111;
            } else {
                if (i23 != 0) {
                    f13 = 240.0f;
                }
                if (i14 != 0) {
                    f16 = 60.0f;
                } else {
                    f16 = f14;
                }
                if (i16 != 0) {
                    f17 = 1.0f;
                } else {
                    f17 = f15;
                }
                if (i18 != 0) {
                    i21 = IntCompanionObject.MAX_VALUE;
                } else {
                    i21 = i19;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111115 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111115 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111111115.ivfTYNl(modifier), 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111116.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E111111115);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111117.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn119, mY3jR111111117.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR111111117.dUI84());
                function2AXYSYCVY = mY3jR111111117.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111111116, mY3jR111111117.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS119 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111117 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111111115, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-389591151);
                if ((i13 & 896) == 256) {
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E111111117, (Function1) objSgXstV, sFMiYaMK94T, 6);
                com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA119 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
                sFMiYa2 = sFMiYaMK94T;
                float f2119 = f17;
                int i21112 = i21;
                com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA119), bv3FS119.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR111111115, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111111116.ivfTYNl()), false, false, null, f2119, i21112, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f18 = f16;
                f19 = f13;
                f20 = f2119;
                i22 = i21112;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 196608;
        i19 = i10;
        if ((74899 & i13) == 74898) {
            if (i23 != 0) {
                f13 = 240.0f;
            }
            if (i14 != 0) {
                f16 = 60.0f;
            } else {
                f16 = f14;
            }
            if (i16 != 0) {
                f17 = 1.0f;
            } else {
                f17 = f15;
            }
            if (i18 != 0) {
                i21 = IntCompanionObject.MAX_VALUE;
            } else {
                i21 = i19;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR111111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111118 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111111118.ivfTYNl(modifier), 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn1110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111119.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E111111118);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111111110.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1110, mY3jR1111111110.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1110, mY3jR1111111110.dUI84());
            function2AXYSYCVY = mY3jR1111111110.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111111119, mY3jR1111111110.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111110 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR111111118, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(-389591151);
            if ((i13 & 896) == 256) {
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1111111110, (Function1) objSgXstV, sFMiYaMK94T, 6);
            com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA1110 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
            sFMiYa2 = sFMiYaMK94T;
            float f21110 = f17;
            int i21113 = i21;
            com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA1110), bv3FS1110.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR111111118, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR111111119.ivfTYNl()), false, false, null, f21110, i21113, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f18 = f16;
            f19 = f13;
            f20 = f21110;
            i22 = i21113;
        } else {
            if (i23 != 0) {
                f13 = 240.0f;
            }
            if (i14 != 0) {
                f16 = 60.0f;
            } else {
                f16 = f14;
            }
            if (i16 != 0) {
                f17 = 1.0f;
            } else {
                f17 = f15;
            }
            if (i18 != 0) {
                i21 = IntCompanionObject.MAX_VALUE;
            } else {
                i21 = i19;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1814182501, i13, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.LottieAnimationWithCircularBackground (PaytmVoiceSearchBottomSheetFragment.kt:545)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR1111111111 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111111 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111111111.ivfTYNl(modifier), 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111111112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn1111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111111112.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E1111111111);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111111113.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1111, mY3jR1111111113.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111, mY3jR1111111113.dUI84());
            function2AXYSYCVY = mY3jR1111111113.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111111112, mY3jR1111111113.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111113 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR1111111111, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(-389591151);
            if ((i13 & 896) == 256) {
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.design.element.RVhqXS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5n1dZn.ujRx4Hw0(f13, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhOsx7Pl0E1111111113, (Function1) objSgXstV, sFMiYaMK94T, 6);
            com.airbnb.lottie.compose.Lx1jI lx1jIJAM6dcNA1111 = com.airbnb.lottie.compose.U080F.jAM6dcNA(com.airbnb.lottie.compose.VVpVRy.MY3jR.eszJ2B0a(com.airbnb.lottie.compose.VVpVRy.MY3jR.aXYSYCVY(animationFileName)), null, null, null, null, null, sFMiYaMK94T, 0, 62);
            sFMiYa2 = sFMiYaMK94T;
            float f21111 = f17;
            int i21114 = i21;
            com.airbnb.lottie.compose.N1vNRFSd.eszJ2B0a(egPsQi(lx1jIJAM6dcNA1111), bv3FS1111.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR1111111111, fxz8mb.GU39Hcg.qLLw0g(f16)), mY3jR1111111112.ivfTYNl()), false, false, null, f21111, i21114, false, false, false, null, false, false, null, null, null, false, false, null, false, null, sFMiYa2, (i13 << 3) & 4128768, 0, 0, 2097052);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f18 = f16;
            f19 = f13;
            f20 = f21111;
            i22 = i21114;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Ic4QO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5n1dZn.eLTtT(this.njNibPNp, animationFileName, modifier, f19, f18, f20, i22, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final androidx.compose.runtime.FjjWA4N jMuFaJ() {
        return (androidx.compose.runtime.FjjWA4N) this.hintText.getValue();
    }

    public final void k3ZBqHt3() {
        dismiss();
        RVm1H rVm1H = this.mListener;
        if (rVm1H != null) {
            rVm1H.wF4dOnYr();
        }
        Tc.RFQ3AA8.MY3jR.aXYSYCVY(Tc.RFQ3AA8.eszJ2B0a, null, "listening_screen_use_keyboard_clicked", null, null, lJbmTkk(), hmKWj3(), null, null, 205, null);
    }

    public final void l67YuttP(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1071025956);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1071025956, i11, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.ListeningUI (PaytmVoiceSearchBottomSheetFragment.kt:376)");
            }
            jqavh2 = jqavh;
            aDAs2Wj(jqavh2, Kc.HicDZW.mic_listening, 0.0f, 0, sFMiYaMK94T, (i11 & 14) | ((i11 << 9) & 57344), 12);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.ZCSXESq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5n1dZn.dtqdTx(this.njNibPNp, jqavh2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final androidx.compose.runtime.FjjWA4N nXpFZpm() {
        return (androidx.compose.runtime.FjjWA4N) this.text.getValue();
    }

    public final void oTNo2(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1806353105);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1806353105, i11, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.ErrorUI (PaytmVoiceSearchBottomSheetFragment.kt:391)");
            }
            jqavh2 = jqavh;
            aDAs2Wj(jqavh2, Kc.HicDZW.error_state, 0.0f, 1, sFMiYaMK94T, (i11 & 14) | 3072 | ((i11 << 9) & 57344), 4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.DVb0tc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5n1dZn.verQq(this.njNibPNp, jqavh2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        hYBrF(getContext());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(990279992, true, new LNd998w()));
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Pc.GU39Hcg gU39Hcg = this.voiceRecognition;
        if (gU39Hcg != null) {
            gU39Hcg.aXYSYCVY();
        }
        RVm1H rVm1H = this.mListener;
        if (rVm1H != null) {
            rVm1H.sjlceay();
        }
        if (this.voiceState.getValue() != N5eB4Pb.RESULT_FOUND) {
            Tc.RFQ3AA8.MY3jR.aXYSYCVY(Tc.RFQ3AA8.eszJ2B0a, "voice_search", "listening_screen_dismissed", null, CollectionsKt.arrayListOf(this.crossIconClicked ? "cross_clicked" : "tap_outside_dismissed"), lJbmTkk(), hmKWj3(), null, null, 196, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Pc.GU39Hcg gU39Hcg = this.voiceRecognition;
        if (gU39Hcg != null) {
            gU39Hcg.eszJ2B0a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Tc.RFQ3AA8.MY3jR.aXYSYCVY(Tc.RFQ3AA8.eszJ2B0a, "voice_search", "listening_screen_loaded", null, null, lJbmTkk(), hmKWj3(), null, null, 204, null);
    }

    public final void s6YWl(RVm1H listener) {
        this.mListener = listener;
    }

    public final void vpxfL5() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new N1vNRFSd(null), 3, null);
    }

    public final void xUx1Ru(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-11223832);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-11223832, i11, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.ProcessingUI (PaytmVoiceSearchBottomSheetFragment.kt:386)");
            }
            jqavh2 = jqavh;
            ii763sXT("paytm_loader_inverse.lottie", jqavh2, 0.0f, 0.0f, 0.7f, 0, sFMiYaMK94T, ((i11 << 3) & 112) | 24582 | ((i11 << 15) & 3670016), 44);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.Kzoay5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5n1dZn.b2Rm3GCi(this.njNibPNp, jqavh2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final androidx.compose.runtime.FjjWA4N yCg4C59z() {
        return (androidx.compose.runtime.FjjWA4N) this.useKeyboardText.getValue();
    }

    public final void zqnm7T(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        boolean z10;
        N5eB4Pb n5eB4Pb;
        Continuation continuation;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1020526818);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.aNB31q(this) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1020526818, i11, -1, "net.one97.paytm.design.element.PaytmVoiceSearchBottomSheetFragment.VoiceSearchBottomSheet (PaytmVoiceSearchBottomSheetFragment.kt:175)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(24));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K = o5z56vt6.eLbhX59K(mY3jR, mY3jR2.dUI84());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            int i12 = AAnYcst.eszJ2B0a[((N5eB4Pb) this.voiceState.getValue()).ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    sFMiYaMK94T.rJCQt16(-883271950);
                    float f11 = 240;
                    bbm3Ae8Q(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(bv3FS.dUI84(mY3jR, mY3jR2.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f11)), fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, (i11 << 3) & 112);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit = Unit.INSTANCE;
                } else if (i12 == 3) {
                    sFMiYaMK94T.rJCQt16(-882876173);
                    float f12 = 240;
                    xUx1Ru(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(bv3FS.dUI84(mY3jR, mY3jR2.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f12)), fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, (i11 << 3) & 112);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit2 = Unit.INSTANCE;
                } else if (i12 == 4) {
                    sFMiYaMK94T.rJCQt16(-882486472);
                    float f13 = 240;
                    oTNo2(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(bv3FS.dUI84(mY3jR, mY3jR2.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f13)), fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, (i11 << 3) & 112);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit3 = Unit.INSTANCE;
                } else {
                    if (i12 != 5) {
                        sFMiYaMK94T.rJCQt16(-444176999);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(-882113108);
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit4 = Unit.INSTANCE;
                }
                z10 = false;
            } else {
                sFMiYaMK94T.rJCQt16(-884552901);
                androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(mY3jR, mY3jR2.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-444166085);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-444163221);
                boolean zANB31q = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.design.element.Sg6cNNJ
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5n1dZn.gPR8wSDL(this.njNibPNp);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhDUI84, vVpVRy, null, false, null, null, (Function0) objSgXstV2, 28, null);
                z10 = false;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
                Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                float f14 = 240;
                l67YuttP(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(bv3FS.dUI84(mY3jR, mY3jR2.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f14)), fxz8mb.GU39Hcg.qLLw0g(f14)), sFMiYaMK94T, (i11 << 3) & 112);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
                Unit unit5 = Unit.INSTANCE;
            }
            String str = (String) nXpFZpm().getValue();
            long jAXYSYCVY = Oc.MY3jR.aXYSYCVY();
            long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
            androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR5 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
            androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp = mY3jR5.zDWsfFRp();
            int iEszJ2B0a5 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
            androidx.compose.ui.text.font.ZKBAd zKBAdAXYSYCVY = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY();
            androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR6 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
            int i13 = i11;
            androidx.compose.material.HTDmd.aXYSYCVY(str, bv3FS.dUI84(mY3jR, mY3jR2.aXYSYCVY()), jAXYSYCVY, jRjljd6i, null, zKBAdAXYSYCVY, rNKsLmdZDWsfFRp, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a5), 0L, mY3jR6.aXYSYCVY(), false, 2, 0, null, null, sFMiYaMK94T, 200064, 3120, 120208);
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            sFMiYa2.rJCQt16(54924289);
            Object value = this.voiceState.getValue();
            N5eB4Pb n5eB4Pb2 = N5eB4Pb.ERROR;
            if (value != n5eB4Pb2) {
                String str2 = (String) jMuFaJ().getValue();
                long jELbhX59K = Oc.MY3jR.eLbhX59K();
                long jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(14);
                androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp2 = mY3jR5.zDWsfFRp();
                int iAXYSYCVY = mY3jR6.aXYSYCVY();
                androidx.compose.ui.JQAVH jqavhELbhX59K2 = o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), mY3jR2.dUI84());
                n5eB4Pb = n5eB4Pb2;
                androidx.compose.material.HTDmd.aXYSYCVY(str2, jqavhELbhX59K2, jELbhX59K, jRjljd6i2, null, null, rNKsLmdZDWsfFRp2, 0L, null, null, 0L, iAXYSYCVY, false, 1, 0, null, null, sFMiYa2, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 3120, 120752);
                sFMiYa2 = sFMiYa2;
            } else {
                n5eB4Pb = n5eB4Pb2;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(54943506);
            if (this.voiceState.getValue() == n5eB4Pb) {
                continuation = null;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR, 1.0f), mY3jR2.dUI84(), false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
                Function0 function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn4, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
                Function2 function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a6));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY5);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
                bPMWP(sFMiYa2, i13 & 14);
                sFMiYa2.dUI84();
            } else {
                continuation = null;
            }
            sFMiYa2.uYRSwDm();
            float f15 = 32;
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0575: INVOKE (r10v16 'jqavhELbhX59K3' androidx.compose.ui.JQAVH) = 
                  (r2v5 'o5z56vt6' androidx.compose.foundation.layout.O5Z56VT6)
                  (wrap androidx.compose.ui.JQAVH:0x056b: INVOKE 
                  (r40v0 ?? I:androidx.compose.ui.JQAVH)
                  (0.0f float)
                  (wrap float:0x055d: INVOKE (r3v6 'f15' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:1374))
                  (0.0f float)
                  (wrap float:0x0561: INVOKE (r11v0 'f10' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:1378))
                  (5 int)
                  (null java.lang.Object)
                 STATIC call: androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:1388))
                  (wrap androidx.compose.ui.RFQ3AA8$AAnYcst:0x0571: INVOKE (r29v0 'mY3jR2' androidx.compose.ui.RFQ3AA8$MY3jR) VIRTUAL call: androidx.compose.ui.RFQ3AA8.MY3jR.dUI84():androidx.compose.ui.RFQ3AA8$AAnYcst A[MD:():androidx.compose.ui.RFQ3AA8$AAnYcst (m), WRAPPED] (LINE:1394))
                 INTERFACE call: androidx.compose.foundation.layout.NUIvmoc.eLbhX59K(androidx.compose.ui.JQAVH, androidx.compose.ui.RFQ3AA8$AAnYcst):androidx.compose.ui.JQAVH A[DECLARE_VAR, MD:(androidx.compose.ui.JQAVH, androidx.compose.ui.RFQ3AA8$AAnYcst):androidx.compose.ui.JQAVH (m)] (LINE:1398) in method: net.one97.paytm.design.element.C5n1dZn.zqnm7T(androidx.compose.runtime.SFMiYa, int):void, file: classes12.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r40v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1861
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.design.element.C5n1dZn.zqnm7T(androidx.compose.runtime.SFMiYa, int):void");
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Pc.GU39Hcg {
            public final /* synthetic */ C5n1dZn zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Context context, C5n1dZn c5n1dZn, int i10) {
                super(context, i10);
                this.zDWsfFRp = c5n1dZn;
            }

            @Override // Pc.GU39Hcg
            public void ivfTYNl(String str) {
                if (str != null) {
                    C5n1dZn c5n1dZn = this.zDWsfFRp;
                    if (StringsKt.isBlank(StringsKt.trim((CharSequence) str).toString())) {
                        return;
                    }
                    c5n1dZn.jMuFaJ().setValue("");
                    c5n1dZn.nXpFZpm().setValue(str);
                }
            }

            @Override // Pc.GU39Hcg
            public void osx7Pl0E(String str) {
                this.zDWsfFRp.voiceState.setValue(N5eB4Pb.RESULT_FOUND);
                if (str != null) {
                    this.zDWsfFRp.nXpFZpm().setValue(str);
                }
            }

            @Override // Pc.GU39Hcg
            public void zDWsfFRp(String str) {
                if (this.zDWsfFRp.voiceState.getValue() != N5eB4Pb.RESULT_FOUND) {
                    eszJ2B0a();
                    this.zDWsfFRp.voiceState.setValue(N5eB4Pb.ERROR);
                    Tc.RFQ3AA8.MY3jR.aXYSYCVY(Tc.RFQ3AA8.eszJ2B0a, "voice_search", "error_screen_loaded", null, CollectionsKt.arrayListOf(Intrinsics.areEqual(str, "No match") ? "user_timeout" : "api_non_reponse"), this.zDWsfFRp.lJbmTkk(), this.zDWsfFRp.hmKWj3(), null, null, 196, null);
                }
            }

            @Override // Pc.GU39Hcg
            public void oZ7qYn() {
            }

            @Override // Pc.GU39Hcg
            public void dUI84(float f10) {
            }
        }
    }
