package androidx.compose.ui.tooling;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.EY5bX;
import androidx.activity.RNKsLmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.IMpOqqn;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.Kb9URZ;
import androidx.compose.ui.text.font.AXWzg4r;
import androidx.lifecycle.CPitRVD;
import androidx.lifecycle.PGzD6265;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.ROakya;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.VaiTyLF;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u000b*\b\u008a\u0001\u008e\u0001\u0092\u0001\u0096\u0001\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J%\u0010$\u001a\u0004\u0018\u00010\u001b*\u00020\u001e2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010\u0015J\u001d\u0010)\u001a\u00020\u00132\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130'H\u0003¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,J7\u00102\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0013H\u0014¢\u0006\u0004\b4\u0010\u0015J\u0017\u00107\u001a\u00020\u00132\u0006\u00106\u001a\u000205H\u0014¢\u0006\u0004\b7\u00108J\u009f\u0001\u0010G\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0016\b\u0002\u0010<\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001e\u0018\u00010;2\b\b\u0002\u0010=\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\f2\b\b\u0002\u0010?\u001a\u00020\f2\b\b\u0002\u0010A\u001a\u00020@2\b\b\u0002\u0010B\u001a\u00020\f2\b\b\u0002\u0010C\u001a\u00020\f2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130'2\u000e\b\u0002\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00130'H\u0001¢\u0006\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010?\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010QR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00100S8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001b0S8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010U\u001a\u0004\b\\\u0010W\"\u0004\b]\u0010YR\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010JR\u0016\u0010f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010QR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00130'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR&\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130'0n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bo\u0010p\u0012\u0004\bq\u0010\u0015R\u0016\u0010B\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010QR\u0016\u0010C\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010QR\u0016\u0010D\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010JR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00130'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\"\u0010|\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bw\u0010Q\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR1\u0010\u0089\u0001\u001a\u00030\u0081\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u0012\u0005\b\u0088\u0001\u0010\u0015\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010\u009c\u0001\u001a\u00020\u001b*\u00020\u000b8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\u009f\u0001\u001a\u00020\b*\u00020\u000b8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006 \u0001"}, d2 = {"Landroidx/compose/ui/tooling/ComposeViewAdapter;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ltmwql/RFQ3AA8;", "", "uYRSwDm", "(Ltmwql/RFQ3AA8;)Z", "oyaOvpOs", "Landroidx/compose/ui/tooling/SFMiYa;", "bsO5Vo", "(Ltmwql/RFQ3AA8;)Landroidx/compose/ui/tooling/SFMiYa;", "", "n84TFkA9", "()V", "dUI84", "oZ7qYn", "uTIfLNK0", "Lfxz8mb/VI3TfJlk;", "box", "", "zPJpxWz", "(Ltmwql/RFQ3AA8;Lfxz8mb/VI3TfJlk;)Ljava/lang/String;", "", "Ljava/lang/reflect/Method;", "rjljd6i", "(Ljava/lang/Object;)Ljava/lang/reflect/Method;", "x", "y", "rtsRj", "(Ljava/lang/Object;II)Ljava/lang/String;", "jAM6dcNA", "Lkotlin/Function0;", "content", "eszJ2B0a", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;I)V", "yxejkub", "(Landroid/util/AttributeSet;)V", "changed", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "onLayout", "(ZIIII)V", "onAttachedToWindow", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "className", "methodName", "Ljava/lang/Class;", "parameterProvider", "parameterProviderIndex", "debugPaintBounds", "debugViewInfos", "", "animationClockStartTime", "forceCompositionInvalidation", "lookForDesignInfoProviders", "designInfoProvidersArgument", "onCommit", "onDraw", "mTWLV", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;IZZJZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Landroidx/compose/ui/platform/ComposeView;", "vo5p9AUA", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "gmzPK", "Z", "zYD7SXW6", "", "xINpNt2d", "Ljava/util/List;", "getViewInfos$ui_tooling_release", "()Ljava/util/List;", "setViewInfos$ui_tooling_release", "(Ljava/util/List;)V", "viewInfos", "fdmP9GD", "getDesignInfoList$ui_tooling_release", "setDesignInfoList$ui_tooling_release", "designInfoList", "Landroidx/compose/ui/tooling/N1vNRFSd;", "vskcqLTQ", "Landroidx/compose/ui/tooling/N1vNRFSd;", "slotTableRecord", "pz7TsV", "composableName", "dNE3s", "hasAnimations", "Landroidx/compose/ui/tooling/VVpVRy;", "i2VlO", "Landroidx/compose/ui/tooling/VVpVRy;", "delayedException", "zigsCJW", "Lkotlin/jvm/functions/Function2;", "previewComposition", "Landroidx/compose/runtime/FjjWA4N;", "ca3iT", "Landroidx/compose/runtime/FjjWA4N;", "getContent$annotations", "bBHqyf", "xnFvJEz", "cOkM2", "sRtu3PUY", "Lkotlin/jvm/functions/Function0;", "ytgMq", "getStitchTrees$ui_tooling_release", "()Z", "setStitchTrees$ui_tooling_release", "(Z)V", "stitchTrees", "Landroid/graphics/Paint;", "lw3QOa", "Landroid/graphics/Paint;", "debugBoundsPaint", "Landroidx/compose/ui/tooling/animation/GU39Hcg;", "qLTwSRg", "Landroidx/compose/ui/tooling/animation/GU39Hcg;", "getClock$ui_tooling_release", "()Landroidx/compose/ui/tooling/animation/GU39Hcg;", "setClock$ui_tooling_release", "(Landroidx/compose/ui/tooling/animation/GU39Hcg;)V", "getClock$ui_tooling_release$annotations", "clock", "androidx/compose/ui/tooling/ComposeViewAdapter$RFQ3AA8", "kEFka3", "Landroidx/compose/ui/tooling/ComposeViewAdapter$RFQ3AA8;", "FakeSavedStateRegistryOwner", "androidx/compose/ui/tooling/ComposeViewAdapter$LNd998w", "nhkrxQ", "Landroidx/compose/ui/tooling/ComposeViewAdapter$LNd998w;", "FakeViewModelStoreOwner", "androidx/compose/ui/tooling/ComposeViewAdapter$AAnYcst", "gzG2nSGx", "Landroidx/compose/ui/tooling/ComposeViewAdapter$AAnYcst;", "FakeOnBackPressedDispatcherOwner", "androidx/compose/ui/tooling/ComposeViewAdapter$MY3jR", "aunfN", "Landroidx/compose/ui/tooling/ComposeViewAdapter$MY3jR;", "FakeActivityResultRegistryOwner", "qLLw0g", "(Ltmwql/RFQ3AA8;)Ljava/lang/String;", HawkEyeUtils.FILE_NAME, "q1ORKN", "(Ltmwql/RFQ3AA8;)I", HawkEyeUtils.LINE_NUMBER, "ui-tooling_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposeViewAdapter extends FrameLayout {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final MY3jR FakeActivityResultRegistryOwner;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean forceCompositionInvalidation;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String designInfoProvidersArgument;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final FjjWA4N content;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean hasAnimations;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public List designInfoList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean debugViewInfos;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final AAnYcst FakeOnBackPressedDispatcherOwner;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final androidx.compose.ui.tooling.VVpVRy delayedException;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final RFQ3AA8 FakeSavedStateRegistryOwner;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Paint debugBoundsPaint;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final LNd998w FakeViewModelStoreOwner;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String composableName;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public androidx.compose.ui.tooling.animation.GU39Hcg clock;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Function0 onDraw;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ComposeView composeView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final androidx.compose.ui.tooling.N1vNRFSd slotTableRecord;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public List viewInfos;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean lookForDesignInfoProviders;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean stitchTrees;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean debugPaintBounds;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Function2 previewComposition;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public final EY5bX njNibPNp = new EY5bX(null, 1, null);

        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RkdvoZ
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PGzD6265 getLifecycle() {
            return ComposeViewAdapter.this.FakeSavedStateRegistryOwner.aXYSYCVY();
        }

        @Override // androidx.activity.RNKsLmd
        public EY5bX getOnBackPressedDispatcher() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function2 {
        final /* synthetic */ long $animationClockStartTime;
        final /* synthetic */ String $className;
        final /* synthetic */ String $methodName;
        final /* synthetic */ Function0<Unit> $onCommit;
        final /* synthetic */ Class<Object> $parameterProvider;
        final /* synthetic */ int $parameterProviderIndex;
        final /* synthetic */ ComposeViewAdapter this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            final /* synthetic */ long $animationClockStartTime;
            final /* synthetic */ String $className;
            final /* synthetic */ String $methodName;
            final /* synthetic */ Class<Object> $parameterProvider;
            final /* synthetic */ int $parameterProviderIndex;
            final /* synthetic */ ComposeViewAdapter this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends Lambda implements Function0 {
                final /* synthetic */ String $className;
                final /* synthetic */ androidx.compose.runtime.SFMiYa $composer;
                final /* synthetic */ String $methodName;
                final /* synthetic */ Class<Object> $parameterProvider;
                final /* synthetic */ int $parameterProviderIndex;
                final /* synthetic */ ComposeViewAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(String str, String str2, androidx.compose.runtime.SFMiYa sFMiYa, Class<Object> cls, int i10, ComposeViewAdapter composeViewAdapter) {
                    super(0);
                    this.$className = str;
                    this.$methodName = str2;
                    this.$composer = sFMiYa;
                    this.$parameterProvider = cls;
                    this.$parameterProviderIndex = i10;
                    this.this$0 = composeViewAdapter;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m259invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m259invoke() {
                    Throwable cause;
                    try {
                        androidx.compose.ui.tooling.MY3jR mY3jR = androidx.compose.ui.tooling.MY3jR.eszJ2B0a;
                        String str = this.$className;
                        String str2 = this.$methodName;
                        androidx.compose.runtime.SFMiYa sFMiYa = this.$composer;
                        Object[] objArrOsx7Pl0E = androidx.compose.ui.tooling.JQAVH.osx7Pl0E(this.$parameterProvider, this.$parameterProviderIndex);
                        mY3jR.dUI84(str, str2, sFMiYa, Arrays.copyOf(objArrOsx7Pl0E, objArrOsx7Pl0E.length));
                    } catch (Throwable th2) {
                        Throwable th3 = th2;
                        while ((th3 instanceof ReflectiveOperationException) && (cause = th3.getCause()) != null) {
                            th3 = cause;
                        }
                        this.this$0.delayedException.eszJ2B0a(th3);
                        throw th2;
                    }
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.tooling.ComposeViewAdapter$Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0549MY3jR extends Lambda implements Function0 {
                final /* synthetic */ ComposeViewAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0549MY3jR(ComposeViewAdapter composeViewAdapter) {
                    super(0);
                    this.this$0 = composeViewAdapter;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m260invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m260invoke() {
                    View childAt = this.this$0.getChildAt(0);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
                    KeyEvent.Callback childAt2 = ((ComposeView) childAt).getChildAt(0);
                    Kb9URZ kb9URZ = childAt2 instanceof Kb9URZ ? (Kb9URZ) childAt2 : null;
                    if (kb9URZ != null) {
                        kb9URZ.bsO5Vo();
                    }
                    androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.uYRSwDm();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String str, String str2, Class<Object> cls, int i10, ComposeViewAdapter composeViewAdapter, long j10) {
                super(2);
                this.$className = str;
                this.$methodName = str2;
                this.$parameterProvider = cls;
                this.$parameterProviderIndex = i10;
                this.this$0 = composeViewAdapter;
                this.$animationClockStartTime = j10;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                androidx.compose.runtime.SFMiYa sFMiYa2;
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(320194433, i10, -1, "androidx.compose.ui.tooling.ComposeViewAdapter.init.<anonymous>.<anonymous> (ComposeViewAdapter.android.kt:497)");
                }
                boolean zMTWLV = sFMiYa.mTWLV(this.$className) | sFMiYa.mTWLV(this.$methodName) | sFMiYa.aNB31q(sFMiYa) | sFMiYa.aNB31q(this.$parameterProvider) | sFMiYa.n84TFkA9(this.$parameterProviderIndex) | sFMiYa.aNB31q(this.this$0);
                String str = this.$className;
                String str2 = this.$methodName;
                Class<Object> cls = this.$parameterProvider;
                int i11 = this.$parameterProviderIndex;
                ComposeViewAdapter composeViewAdapter = this.this$0;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    sFMiYa2 = sFMiYa;
                    objSgXstV = new AAnYcst(str, str2, sFMiYa2, cls, i11, composeViewAdapter);
                    sFMiYa2.z3luKc(objSgXstV);
                } else {
                    sFMiYa2 = sFMiYa;
                }
                Function0 function0 = (Function0) objSgXstV;
                if (this.$animationClockStartTime >= 0) {
                    sFMiYa2.rJCQt16(-967718059);
                    ComposeViewAdapter composeViewAdapter2 = this.this$0;
                    boolean zANB31q = sFMiYa2.aNB31q(composeViewAdapter2);
                    ComposeViewAdapter composeViewAdapter3 = this.this$0;
                    Object objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new C0549MY3jR(composeViewAdapter3);
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    composeViewAdapter2.setClock$ui_tooling_release(new androidx.compose.ui.tooling.animation.GU39Hcg((Function0) objSgXstV2));
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-966635973);
                    sFMiYa2.uYRSwDm();
                }
                function0.invoke();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Function0<Unit> function0, ComposeViewAdapter composeViewAdapter, String str, String str2, Class<Object> cls, int i10, long j10) {
            super(2);
            this.$onCommit = function0;
            this.this$0 = composeViewAdapter;
            this.$className = str;
            this.$methodName = str2;
            this.$parameterProvider = cls;
            this.$parameterProviderIndex = i10;
            this.$animationClockStartTime = j10;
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
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-2046245106, i10, -1, "androidx.compose.ui.tooling.ComposeViewAdapter.init.<anonymous> (ComposeViewAdapter.android.kt:494)");
            }
            CWlPQz9u.rjljd6i(this.$onCommit, sFMiYa, 0);
            ComposeViewAdapter composeViewAdapter = this.this$0;
            composeViewAdapter.eszJ2B0a(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(320194433, true, new MY3jR(this.$className, this.$methodName, this.$parameterProvider, this.$parameterProviderIndex, composeViewAdapter, this.$animationClockStartTime), sFMiYa, 54), sFMiYa, 6);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class GU39Hcg extends FunctionReferenceImpl implements Function0 {
        public GU39Hcg(Object obj) {
            super(0, obj, ComposeViewAdapter.class, "requestLayout", "requestLayout()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m261invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m261invoke() {
            ((ComposeViewAdapter) this.receiver).requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        public HicDZW() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(tmwql.RFQ3AA8 rfq3aa8) {
            boolean z10;
            if (Intrinsics.areEqual(rfq3aa8.osx7Pl0E(), "remember") || !ComposeViewAdapter.this.uTIfLNK0(rfq3aa8)) {
                Collection collectionAXYSYCVY = rfq3aa8.aXYSYCVY();
                ComposeViewAdapter composeViewAdapter = ComposeViewAdapter.this;
                if (!(collectionAXYSYCVY instanceof Collection) || !collectionAXYSYCVY.isEmpty()) {
                    Iterator it2 = collectionAXYSYCVY.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            tmwql.RFQ3AA8 rfq3aa9 = (tmwql.RFQ3AA8) it2.next();
                            if (Intrinsics.areEqual(rfq3aa9.osx7Pl0E(), "remember") && composeViewAdapter.uTIfLNK0(rfq3aa9)) {
                                z10 = true;
                            }
                        }
                    }
                }
                z10 = false;
            } else {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        public static final JQAVH INSTANCE = new JQAVH();

        public JQAVH() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m262invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m262invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements VaiTyLF {
        public final PNhZ1c njNibPNp;
        public final PNhZ1c vo5p9AUA;

        public LNd998w() {
            PNhZ1c pNhZ1c = new PNhZ1c();
            this.njNibPNp = pNhZ1c;
            this.vo5p9AUA = pNhZ1c;
        }

        @Override // androidx.lifecycle.VaiTyLF
        public PNhZ1c getViewModelStore() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function0 {
        public static final Lx1jI INSTANCE = new Lx1jI();

        public Lx1jI() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m263invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m263invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements by9d0b1.N1vNRFSd {
        public final C0550MY3jR njNibPNp = new C0550MY3jR();

        /* JADX INFO: renamed from: androidx.compose.ui.tooling.ComposeViewAdapter$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0550MY3jR extends by9d0b1.LNd998w {
            @Override // by9d0b1.LNd998w
            public void rjljd6i(int i10, bvyou.MY3jR mY3jR, Object obj, ypmo8tp.N1vNRFSd n1vNRFSd) {
                throw new IllegalStateException("Calling launch() is not supported in Preview");
            }
        }

        @Override // by9d0b1.N1vNRFSd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public C0550MY3jR getActivityResultRegistry() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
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
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1475548980, i10, -1, "androidx.compose.ui.tooling.ComposeViewAdapter.WrapPreview.<anonymous> (ComposeViewAdapter.android.kt:443)");
            }
            androidx.compose.ui.tooling.W7Cnq5.eszJ2B0a(ComposeViewAdapter.this.slotTableRecord, this.$content, sFMiYa, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements sw8h7mi.JQAVH {
        public final PGzD6265 njNibPNp;
        public final sw8h7mi.HicDZW vo5p9AUA;

        public RFQ3AA8() {
            PGzD6265 pGzD6265EszJ2B0a = PGzD6265.qLLw0g.eszJ2B0a(this);
            this.njNibPNp = pGzD6265EszJ2B0a;
            sw8h7mi.HicDZW hicDZWAXYSYCVY = sw8h7mi.HicDZW.eLbhX59K.aXYSYCVY(this);
            hicDZWAXYSYCVY.zDWsfFRp(new Bundle());
            this.vo5p9AUA = hicDZWAXYSYCVY;
            pGzD6265EszJ2B0a.uYRSwDm(VI3TfJlk.AAnYcst.RESUMED);
        }

        public final PGzD6265 aXYSYCVY() {
            return this.njNibPNp;
        }

        @Override // androidx.lifecycle.RkdvoZ
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PGzD6265 getLifecycle() {
            return this.njNibPNp;
        }

        @Override // sw8h7mi.JQAVH
        public sw8h7mi.W7Cnq5 getSavedStateRegistry() {
            return this.vo5p9AUA.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function0 {
        public static final VVpVRy INSTANCE = new VVpVRy();

        public VVpVRy() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m264invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m264invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ComposeViewAdapter.this.eszJ2B0a(this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public ComposeViewAdapter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "ComposeViewAdapter";
        this.composeView = new ComposeView(getContext(), null, 0, 6, null);
        this.viewInfos = CollectionsKt.emptyList();
        this.designInfoList = CollectionsKt.emptyList();
        this.slotTableRecord = androidx.compose.ui.tooling.N1vNRFSd.eszJ2B0a.eszJ2B0a();
        this.composableName = "";
        this.delayedException = new androidx.compose.ui.tooling.VVpVRy();
        this.previewComposition = androidx.compose.ui.tooling.AAnYcst.eszJ2B0a.aXYSYCVY();
        this.content = AWBQ0Hz.ivfTYNl(androidx.compose.ui.tooling.LNd998w.eszJ2B0a, null, 2, null);
        this.designInfoProvidersArgument = "";
        this.onDraw = VVpVRy.INSTANCE;
        this.stitchTrees = true;
        Paint paint = new Paint();
        paint.setPathEffect(new DashPathEffect(new float[]{5.0f, 10.0f, 15.0f, 20.0f}, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(IvVqPzQ.qLLw0g(ANa7XE.aXYSYCVY.zDWsfFRp()));
        this.debugBoundsPaint = paint;
        this.FakeSavedStateRegistryOwner = new RFQ3AA8();
        this.FakeViewModelStoreOwner = new LNd998w();
        this.FakeOnBackPressedDispatcherOwner = new AAnYcst();
        this.FakeActivityResultRegistryOwner = new MY3jR();
        yxejkub(attributeSet);
    }

    public static /* synthetic */ void rJCQt16(ComposeViewAdapter composeViewAdapter, String str, String str2, Class cls, int i10, boolean z10, boolean z11, long j10, boolean z12, boolean z13, String str3, Function0 function0, Function0 function1, int i11, Object obj) {
        composeViewAdapter.mTWLV(str, str2, (i11 & 4) != 0 ? null : cls, (i11 & 8) != 0 ? 0 : i10, (i11 & 16) != 0 ? false : z10, (i11 & 32) != 0 ? false : z11, (i11 & 64) != 0 ? -1L : j10, (i11 & 128) != 0 ? false : z12, (i11 & 256) != 0 ? false : z13, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str3, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? JQAVH.INSTANCE : function0, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Lx1jI.INSTANCE : function1);
    }

    public final SFMiYa bsO5Vo(tmwql.RFQ3AA8 rfq3aa8) {
        String strZDWsfFRp;
        tmwql.LNd998w lNd998w = rfq3aa8 instanceof tmwql.LNd998w ? (tmwql.LNd998w) rfq3aa8 : null;
        Object objDUI84 = lNd998w != null ? lNd998w.dUI84() : null;
        IMpOqqn iMpOqqn = objDUI84 instanceof IMpOqqn ? (IMpOqqn) objDUI84 : null;
        if (rfq3aa8.aXYSYCVY().size() == 1 && uYRSwDm(rfq3aa8) && iMpOqqn == null) {
            return bsO5Vo((tmwql.RFQ3AA8) CollectionsKt.single(rfq3aa8.aXYSYCVY()));
        }
        Collection collectionAXYSYCVY = rfq3aa8.aXYSYCVY();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionAXYSYCVY) {
            if (!oyaOvpOs((tmwql.RFQ3AA8) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(bsO5Vo((tmwql.RFQ3AA8) it2.next()));
        }
        tmwql.JQAVH jqavhZDWsfFRp = rfq3aa8.zDWsfFRp();
        if (jqavhZDWsfFRp == null || (strZDWsfFRp = jqavhZDWsfFRp.zDWsfFRp()) == null) {
            strZDWsfFRp = "";
        }
        String str = strZDWsfFRp;
        tmwql.JQAVH jqavhZDWsfFRp2 = rfq3aa8.zDWsfFRp();
        return new SFMiYa(str, jqavhZDWsfFRp2 != null ? jqavhZDWsfFRp2.aXYSYCVY() : -1, rfq3aa8.eszJ2B0a(), rfq3aa8.zDWsfFRp(), arrayList2, iMpOqqn);
    }

    public final void dUI84() {
        Set setEszJ2B0a = this.slotTableRecord.eszJ2B0a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEszJ2B0a, 10));
        Iterator it2 = setEszJ2B0a.iterator();
        while (it2.hasNext()) {
            arrayList.add(tmwql.GU39Hcg.aXYSYCVY((ejcerpj.MY3jR) it2.next()));
        }
        boolean z10 = this.clock != null;
        androidx.compose.ui.tooling.animation.N1vNRFSd n1vNRFSd = new androidx.compose.ui.tooling.animation.N1vNRFSd(new MutablePropertyReference0Impl(this) { // from class: androidx.compose.ui.tooling.ComposeViewAdapter.W7Cnq5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((ComposeViewAdapter) this.receiver).getClock$ui_tooling_release();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((ComposeViewAdapter) this.receiver).setClock$ui_tooling_release((androidx.compose.ui.tooling.animation.GU39Hcg) obj);
            }
        }, new GU39Hcg(this));
        boolean zOsx7Pl0E = n1vNRFSd.osx7Pl0E(arrayList);
        this.hasAnimations = zOsx7Pl0E;
        if (z10 && zOsx7Pl0E) {
            n1vNRFSd.zDWsfFRp(arrayList);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.forceCompositionInvalidation) {
            jAM6dcNA();
        }
        this.onDraw.invoke();
        if (this.debugPaintBounds) {
            List<SFMiYa> list = this.viewInfos;
            ArrayList<SFMiYa> arrayList = new ArrayList();
            for (SFMiYa sFMiYa : list) {
                CollectionsKt.addAll(arrayList, CollectionsKt.plus((Collection) CollectionsKt.listOf(sFMiYa), (Iterable) sFMiYa.eszJ2B0a()));
            }
            for (SFMiYa sFMiYa2 : arrayList) {
                if (sFMiYa2.oZ7qYn()) {
                    canvas.drawRect(new Rect(sFMiYa2.aXYSYCVY().osx7Pl0E(), sFMiYa2.aXYSYCVY().rjljd6i(), sFMiYa2.aXYSYCVY().dUI84(), sFMiYa2.aXYSYCVY().zDWsfFRp()), this.debugBoundsPaint);
                }
            }
        }
    }

    public final void eszJ2B0a(Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(522143116);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(522143116, i11, -1, "androidx.compose.ui.tooling.ComposeViewAdapter.WrapPreview (ComposeViewAdapter.android.kt:432)");
            }
            LksRT6.aXYSYCVY(new HTDmd[]{CuakH3s9.oZ7qYn().zDWsfFRp(new androidx.compose.ui.tooling.GU39Hcg(getContext())), CuakH3s9.dUI84().zDWsfFRp(AXWzg4r.eszJ2B0a(getContext())), androidx.activity.compose.N1vNRFSd.eszJ2B0a.aXYSYCVY(this.FakeOnBackPressedDispatcherOwner), androidx.activity.compose.LNd998w.eszJ2B0a.eszJ2B0a(this.FakeActivityResultRegistryOwner)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1475548980, true, new N1vNRFSd(function2), sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new XbU7b(function2, i10));
        }
    }

    public final androidx.compose.ui.tooling.animation.GU39Hcg getClock$ui_tooling_release() {
        androidx.compose.ui.tooling.animation.GU39Hcg gU39Hcg = this.clock;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clock");
        return null;
    }

    public final List<String> getDesignInfoList$ui_tooling_release() {
        return this.designInfoList;
    }

    /* JADX INFO: renamed from: getStitchTrees$ui_tooling_release, reason: from getter */
    public final boolean getStitchTrees() {
        return this.stitchTrees;
    }

    public final List<SFMiYa> getViewInfos$ui_tooling_release() {
        return this.viewInfos;
    }

    public final void jAM6dcNA() {
        this.content.setValue(androidx.compose.ui.tooling.AAnYcst.eszJ2B0a.eLbhX59K());
        this.content.setValue(this.previewComposition);
        invalidate();
    }

    public final void mTWLV(String className, String methodName, Class parameterProvider, int parameterProviderIndex, boolean debugPaintBounds, boolean debugViewInfos, long animationClockStartTime, boolean forceCompositionInvalidation, boolean lookForDesignInfoProviders, String designInfoProvidersArgument, Function0 onCommit, Function0 onDraw) {
        this.debugPaintBounds = debugPaintBounds;
        this.debugViewInfos = debugViewInfos;
        this.composableName = methodName;
        this.forceCompositionInvalidation = forceCompositionInvalidation;
        this.lookForDesignInfoProviders = lookForDesignInfoProviders;
        if (designInfoProvidersArgument == null) {
            designInfoProvidersArgument = "";
        }
        this.designInfoProvidersArgument = designInfoProvidersArgument;
        this.onDraw = onDraw;
        androidx.compose.runtime.internal.MY3jR mY3jRELbhX59K = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-2046245106, true, new Bv3FS(onCommit, this, className, methodName, parameterProvider, parameterProviderIndex, animationClockStartTime));
        this.previewComposition = mY3jRELbhX59K;
        this.composeView.setContent(mY3jRELbhX59K);
        invalidate();
    }

    public final void n84TFkA9() {
        Set setEszJ2B0a = this.slotTableRecord.eszJ2B0a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEszJ2B0a, 10));
        Iterator it2 = setEszJ2B0a.iterator();
        while (it2.hasNext()) {
            arrayList.add(bsO5Vo(tmwql.GU39Hcg.aXYSYCVY((ejcerpj.MY3jR) it2.next())));
        }
        List list = CollectionsKt.toList(arrayList);
        if (this.stitchTrees) {
            list = androidx.compose.ui.tooling.Bv3FS.eszJ2B0a(list);
        }
        this.viewInfos = list;
        if (this.debugViewInfos) {
            U080F.eLbhX59K(list, 0, null, 3, null);
        }
    }

    public final void oZ7qYn() {
        Set setEszJ2B0a = this.slotTableRecord.eszJ2B0a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEszJ2B0a, 10));
        Iterator it2 = setEszJ2B0a.iterator();
        while (it2.hasNext()) {
            arrayList.add(tmwql.GU39Hcg.aXYSYCVY((ejcerpj.MY3jR) it2.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            List<tmwql.RFQ3AA8> listAXYSYCVY = androidx.compose.ui.tooling.JQAVH.aXYSYCVY((tmwql.RFQ3AA8) it3.next(), new HicDZW());
            ArrayList arrayList3 = new ArrayList();
            for (tmwql.RFQ3AA8 rfq3aa8 : listAXYSYCVY) {
                String strZPJpxWz = zPJpxWz(rfq3aa8, rfq3aa8.eszJ2B0a());
                if (strZPJpxWz == null) {
                    Iterator it4 = rfq3aa8.aXYSYCVY().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            strZPJpxWz = null;
                            break;
                        }
                        String strZPJpxWz2 = zPJpxWz((tmwql.RFQ3AA8) it4.next(), rfq3aa8.eszJ2B0a());
                        if (strZPJpxWz2 != null) {
                            strZPJpxWz = strZPJpxWz2;
                            break;
                        }
                    }
                }
                if (strZPJpxWz != null) {
                    arrayList3.add(strZPJpxWz);
                }
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        this.designInfoList = arrayList2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ROakya.aXYSYCVY(this.composeView.getRootView(), this.FakeSavedStateRegistryOwner);
        super.onAttachedToWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        this.delayedException.aXYSYCVY();
        n84TFkA9();
        if (this.composableName.length() > 0) {
            dUI84();
            if (this.lookForDesignInfoProviders) {
                oZ7qYn();
            }
        }
    }

    public final boolean oyaOvpOs(tmwql.RFQ3AA8 rfq3aa8) {
        if (!uYRSwDm(rfq3aa8) || !rfq3aa8.aXYSYCVY().isEmpty()) {
            return false;
        }
        tmwql.LNd998w lNd998w = rfq3aa8 instanceof tmwql.LNd998w ? (tmwql.LNd998w) rfq3aa8 : null;
        Object objDUI84 = lNd998w != null ? lNd998w.dUI84() : null;
        return (objDUI84 instanceof IMpOqqn ? (IMpOqqn) objDUI84 : null) == null;
    }

    public final int q1ORKN(tmwql.RFQ3AA8 rfq3aa8) {
        tmwql.JQAVH jqavhZDWsfFRp = rfq3aa8.zDWsfFRp();
        if (jqavhZDWsfFRp != null) {
            return jqavhZDWsfFRp.aXYSYCVY();
        }
        return -1;
    }

    public final String qLLw0g(tmwql.RFQ3AA8 rfq3aa8) {
        String strZDWsfFRp;
        tmwql.JQAVH jqavhZDWsfFRp = rfq3aa8.zDWsfFRp();
        return (jqavhZDWsfFRp == null || (strZDWsfFRp = jqavhZDWsfFRp.zDWsfFRp()) == null) ? "" : strZDWsfFRp;
    }

    public final Method rjljd6i(Object obj) {
        try {
            Class<?> cls = obj.getClass();
            Class cls2 = Integer.TYPE;
            return cls.getDeclaredMethod("getDesignInfo", cls2, cls2, String.class);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final String rtsRj(Object obj, int i10, int i11) {
        Method methodRjljd6i = rjljd6i(obj);
        if (methodRjljd6i == null) {
            return null;
        }
        try {
            Object objInvoke = methodRjljd6i.invoke(obj, Integer.valueOf(i10), Integer.valueOf(i11), this.designInfoProvidersArgument);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            String str = (String) objInvoke;
            if (str.length() == 0) {
                return null;
            }
            return str;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void setClock$ui_tooling_release(androidx.compose.ui.tooling.animation.GU39Hcg gU39Hcg) {
        this.clock = gU39Hcg;
    }

    public final void setDesignInfoList$ui_tooling_release(List<String> list) {
        this.designInfoList = list;
    }

    public final void setStitchTrees$ui_tooling_release(boolean z10) {
        this.stitchTrees = z10;
    }

    public final void setViewInfos$ui_tooling_release(List<SFMiYa> list) {
        this.viewInfos = list;
    }

    public final boolean uTIfLNK0(tmwql.RFQ3AA8 rfq3aa8) {
        Collection collectionELbhX59K = rfq3aa8.eLbhX59K();
        if ((collectionELbhX59K instanceof Collection) && collectionELbhX59K.isEmpty()) {
            return false;
        }
        Iterator it2 = collectionELbhX59K.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if ((next != null ? rjljd6i(next) : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean uYRSwDm(tmwql.RFQ3AA8 rfq3aa8) {
        return qLLw0g(rfq3aa8).length() == 0 && q1ORKN(rfq3aa8) == -1;
    }

    public final void yxejkub(AttributeSet attrs) {
        long j10;
        ROakya.aXYSYCVY(this, this.FakeSavedStateRegistryOwner);
        sw8h7mi.SFMiYa.aXYSYCVY(this, this.FakeSavedStateRegistryOwner);
        CPitRVD.aXYSYCVY(this, this.FakeViewModelStoreOwner);
        addView(this.composeView);
        String attributeValue = attrs.getAttributeValue("http://schemas.android.com/tools", "composableName");
        if (attributeValue == null) {
            return;
        }
        String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(attributeValue, '.', (String) null, 2, (Object) null);
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(attributeValue, '.', (String) null, 2, (Object) null);
        int attributeIntValue = attrs.getAttributeIntValue("http://schemas.android.com/tools", "parameterProviderIndex", 0);
        String attributeValue2 = attrs.getAttributeValue("http://schemas.android.com/tools", "parameterProviderClass");
        Class clsEszJ2B0a = attributeValue2 != null ? androidx.compose.ui.tooling.JQAVH.eszJ2B0a(attributeValue2) : null;
        try {
            j10 = Long.parseLong(attrs.getAttributeValue("http://schemas.android.com/tools", "animationClockStartTime"));
        } catch (Exception unused) {
            j10 = -1;
        }
        rJCQt16(this, strSubstringBeforeLast$default, strSubstringAfterLast$default, clsEszJ2B0a, attributeIntValue, attrs.getAttributeBooleanValue("http://schemas.android.com/tools", "paintBounds", this.debugPaintBounds), attrs.getAttributeBooleanValue("http://schemas.android.com/tools", "printViewInfos", this.debugViewInfos), j10, attrs.getAttributeBooleanValue("http://schemas.android.com/tools", "forceCompositionInvalidation", false), attrs.getAttributeBooleanValue("http://schemas.android.com/tools", "findDesignInfoProviders", this.lookForDesignInfoProviders), attrs.getAttributeValue("http://schemas.android.com/tools", "designInfoProvidersArgument"), null, null, 3072, null);
    }

    public final String zPJpxWz(tmwql.RFQ3AA8 rfq3aa8, fxz8mb.VI3TfJlk vI3TfJlk) {
        String strRtsRj;
        Iterator it2 = rfq3aa8.eLbhX59K().iterator();
        do {
            strRtsRj = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (next != null) {
                strRtsRj = rtsRj(next, vI3TfJlk.osx7Pl0E(), vI3TfJlk.dUI84());
            }
        } while (strRtsRj == null);
        return strRtsRj;
    }

    public static /* synthetic */ void getClock$ui_tooling_release$annotations() {
    }

    private static /* synthetic */ void getContent$annotations() {
    }

    public ComposeViewAdapter(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.TAG = "ComposeViewAdapter";
        this.composeView = new ComposeView(getContext(), null, 0, 6, null);
        this.viewInfos = CollectionsKt.emptyList();
        this.designInfoList = CollectionsKt.emptyList();
        this.slotTableRecord = androidx.compose.ui.tooling.N1vNRFSd.eszJ2B0a.eszJ2B0a();
        this.composableName = "";
        this.delayedException = new androidx.compose.ui.tooling.VVpVRy();
        this.previewComposition = androidx.compose.ui.tooling.AAnYcst.eszJ2B0a.aXYSYCVY();
        this.content = AWBQ0Hz.ivfTYNl(androidx.compose.ui.tooling.LNd998w.eszJ2B0a, null, 2, null);
        this.designInfoProvidersArgument = "";
        this.onDraw = VVpVRy.INSTANCE;
        this.stitchTrees = true;
        Paint paint = new Paint();
        paint.setPathEffect(new DashPathEffect(new float[]{5.0f, 10.0f, 15.0f, 20.0f}, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(IvVqPzQ.qLLw0g(ANa7XE.aXYSYCVY.zDWsfFRp()));
        this.debugBoundsPaint = paint;
        this.FakeSavedStateRegistryOwner = new RFQ3AA8();
        this.FakeViewModelStoreOwner = new LNd998w();
        this.FakeOnBackPressedDispatcherOwner = new AAnYcst();
        this.FakeActivityResultRegistryOwner = new MY3jR();
        yxejkub(attributeSet);
    }
}
