package androidx.compose.ui.window;

import android.R;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.snapshots.RkdvoZ;
import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.XR9Xco;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.CkUmZ9;
import androidx.lifecycle.CPitRVD;
import androidx.lifecycle.ROakya;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u000e\b\u0001\u0018\u0000 ¬\u00012\u00020\u00012\u00020\u0002:\u0002\u00ad\u0001BQ\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0017J#\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0017¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0014¢\u0006\u0004\b*\u0010\u0017J\u000f\u0010+\u001a\u00020\u0004H\u0014¢\u0006\u0004\b+\u0010\u0017J\u001f\u00101\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0010¢\u0006\u0004\b/\u00100J7\u0010:\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020,2\u0006\u00105\u001a\u00020,2\u0006\u00106\u001a\u00020,2\u0006\u00107\u001a\u00020,H\u0010¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u0002022\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J5\u0010?\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0004¢\u0006\u0004\bE\u0010\u0017J\u000f\u0010F\u001a\u00020\u0004H\u0001¢\u0006\u0004\bF\u0010\u0017J\r\u0010G\u001a\u00020\u0004¢\u0006\u0004\bG\u0010\u0017J\r\u0010H\u001a\u00020\u0004¢\u0006\u0004\bH\u0010\u0017J\u0019\u0010J\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020,H\u0016¢\u0006\u0004\bL\u0010MR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R \u0010d\u001a\u00020\u001f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b`\u0010a\u0012\u0004\bc\u0010\u0017\u001a\u0004\bb\u0010!R\"\u0010k\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010q\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010\u001eR5\u0010z\u001a\u0004\u0018\u00010r2\b\u0010s\u001a\u0004\u0018\u00010r8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR/\u0010B\u001a\u0004\u0018\u00010A2\b\u0010s\u001a\u0004\u0018\u00010A8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b{\u0010u\u001a\u0004\b|\u0010}\"\u0004\b~\u0010DR\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0087\u0001\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R;\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\b\u0098\u0001\u0010u\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0005\b&\u0010\u009b\u0001R)\u0010\u009f\u0001\u001a\u0002022\u0006\u0010s\u001a\u0002028\u0014@RX\u0094\u000e¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u0086\u0001R\u0018\u0010£\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0017\u0010¦\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0017\u0010¨\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¥\u0001R\u0017\u0010«\u0001\u001a\u00020\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006®\u0001"}, d2 = {"Landroidx/compose/ui/window/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/CkUmZ9;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/NUIvmoc;", "properties", "", "testTag", "Landroid/view/View;", "composeView", "Lfxz8mb/LNd998w;", "density", "Landroidx/compose/ui/window/Gyx10a;", "initialPositionProvider", "Ljava/util/UUID;", "popupId", "Landroidx/compose/ui/window/VVpVRy;", "popupLayoutHelper", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/NUIvmoc;Ljava/lang/String;Landroid/view/View;Lfxz8mb/LNd998w;Landroidx/compose/ui/window/Gyx10a;Ljava/util/UUID;Landroidx/compose/ui/window/VVpVRy;)V", "rjljd6i", "()V", "zPJpxWz", "rJCQt16", "(Landroidx/compose/ui/window/NUIvmoc;)V", "Lfxz8mb/AXWzg4r;", "layoutDirection", "uTIfLNK0", "(Lfxz8mb/AXWzg4r;)V", "Landroid/view/WindowManager$LayoutParams;", "dUI84", "()Landroid/view/WindowManager$LayoutParams;", "q1ORKN", "Landroidx/compose/runtime/O5Z56VT6;", "parent", "content", "setContent", "(Landroidx/compose/runtime/O5Z56VT6;Lkotlin/jvm/functions/Function2;)V", "Content", "(Landroidx/compose/runtime/SFMiYa;I)V", "onAttachedToWindow", "onDetachedFromWindow", "", "widthMeasureSpec", "heightMeasureSpec", "internalOnMeasure$ui_release", "(II)V", "internalOnMeasure", "", "changed", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "internalOnLayout$ui_release", "(ZIIII)V", "internalOnLayout", "Landroid/view/KeyEvent;", GAUtil.EVENT, "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "uYRSwDm", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/NUIvmoc;Ljava/lang/String;Lfxz8mb/AXWzg4r;)V", "Landroidx/compose/ui/layout/Jg4Z0Io9;", "parentLayoutCoordinates", "mTWLV", "(Landroidx/compose/ui/layout/Jg4Z0Io9;)V", "qLLw0g", "yxejkub", "jAM6dcNA", "oZ7qYn", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "setLayoutDirection", "(I)V", "njNibPNp", "Lkotlin/jvm/functions/Function0;", "vo5p9AUA", "Landroidx/compose/ui/window/NUIvmoc;", "gmzPK", "Ljava/lang/String;", "getTestTag", "()Ljava/lang/String;", "setTestTag", "(Ljava/lang/String;)V", "zYD7SXW6", "Landroid/view/View;", "xINpNt2d", "Landroidx/compose/ui/window/VVpVRy;", "Landroid/view/WindowManager;", "fdmP9GD", "Landroid/view/WindowManager;", "windowManager", "vskcqLTQ", "Landroid/view/WindowManager$LayoutParams;", "getParams$ui_release", "getParams$ui_release$annotations", "params", "pz7TsV", "Landroidx/compose/ui/window/Gyx10a;", "getPositionProvider", "()Landroidx/compose/ui/window/Gyx10a;", "setPositionProvider", "(Landroidx/compose/ui/window/Gyx10a;)V", "positionProvider", "dNE3s", "Lfxz8mb/AXWzg4r;", "getParentLayoutDirection", "()Lfxz8mb/AXWzg4r;", "setParentLayoutDirection", "parentLayoutDirection", "Lfxz8mb/NUIvmoc;", "<set-?>", "i2VlO", "Landroidx/compose/runtime/FjjWA4N;", "getPopupContentSize-bOM6tXw", "()Lfxz8mb/NUIvmoc;", "setPopupContentSize-fhxjrPA", "(Lfxz8mb/NUIvmoc;)V", "popupContentSize", "zigsCJW", "getParentLayoutCoordinates", "()Landroidx/compose/ui/layout/Jg4Z0Io9;", "setParentLayoutCoordinates", "Lfxz8mb/VI3TfJlk;", "ca3iT", "Lfxz8mb/VI3TfJlk;", "parentBounds", "bBHqyf", "Landroidx/compose/runtime/QwG7ExJ;", "getCanCalculatePosition", "()Z", "canCalculatePosition", "Lfxz8mb/GU39Hcg;", "xnFvJEz", "F", "maxSupportedElevation", "Landroid/graphics/Rect;", "cOkM2", "Landroid/graphics/Rect;", "previousWindowVisibleFrame", "Landroidx/compose/runtime/snapshots/RkdvoZ;", "sRtu3PUY", "Landroidx/compose/runtime/snapshots/RkdvoZ;", "snapshotStateObserver", "", "ytgMq", "Ljava/lang/Object;", "backCallback", "lw3QOa", "getContent", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "qLTwSRg", "Z", "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "", "kEFka3", "[I", "locationOnScreen", "getDisplayWidth", "()I", "displayWidth", "getDisplayHeight", "displayHeight", "getSubCompositionView", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "nhkrxQ", "RFQ3AA8", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PopupLayout extends AbstractComposeView implements CkUmZ9 {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final QwG7ExJ canCalculatePosition;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Rect previousWindowVisibleFrame;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public fxz8mb.VI3TfJlk parentBounds;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public fxz8mb.AXWzg4r parentLayoutDirection;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final WindowManager windowManager;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String testTag;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final FjjWA4N popupContentSize;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final int[] locationOnScreen;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final FjjWA4N content;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Function0 onDismissRequest;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Gyx10a positionProvider;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final RkdvoZ snapshotStateObserver;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public NUIvmoc properties;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final WindowManager.LayoutParams params;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final VVpVRy popupLayoutHelper;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final float maxSupportedElevation;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Object backCallback;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final View composeView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final FjjWA4N parentLayoutCoordinates;
    public static final int gzG2nSGx = 8;
    public static final Function1 aunfN = AAnYcst.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PopupLayout) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(PopupLayout popupLayout) {
            if (popupLayout.isAttachedToWindow()) {
                popupLayout.jAM6dcNA();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ fxz8mb.VI3TfJlk $parentBounds;
        final /* synthetic */ long $popupContentSize;
        final /* synthetic */ Ref.LongRef $popupPosition;
        final /* synthetic */ long $windowSize;
        final /* synthetic */ PopupLayout this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Ref.LongRef longRef, PopupLayout popupLayout, fxz8mb.VI3TfJlk vI3TfJlk, long j10, long j11) {
            super(0);
            this.$popupPosition = longRef;
            this.this$0 = popupLayout;
            this.$parentBounds = vI3TfJlk;
            this.$windowSize = j10;
            this.$popupContentSize = j11;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m286invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m286invoke() {
            this.$popupPosition.element = this.this$0.getPositionProvider().eszJ2B0a(this.$parentBounds, this.$windowSize, this.this$0.getParentLayoutDirection(), this.$popupContentSize);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(int i10) {
            super(2);
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            PopupLayout.this.Content(sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fxz8mb.AXWzg4r.values().length];
            try {
                iArr[fxz8mb.AXWzg4r.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fxz8mb.AXWzg4r.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        public W7Cnq5() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Function0<Unit>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(final Function0<Unit> function0) {
            Handler handler = PopupLayout.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                function0.invoke();
                return;
            }
            Handler handler2 = PopupLayout.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.window.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        public XbU7b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Jg4Z0Io9 parentLayoutCoordinates = PopupLayout.this.getParentLayoutCoordinates();
            if (parentLayoutCoordinates == null || !parentLayoutCoordinates.oyaOvpOs()) {
                parentLayoutCoordinates = null;
            }
            return Boolean.valueOf((parentLayoutCoordinates == null || PopupLayout.this.m284getPopupContentSizebOM6tXw() == null) ? false : true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PopupLayout(Function0 function0, NUIvmoc nUIvmoc, String str, View view, fxz8mb.LNd998w lNd998w, Gyx10a gyx10a, UUID uuid, VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        VVpVRy u080f;
        if ((i10 & 128) != 0) {
            u080f = Build.VERSION.SDK_INT >= 29 ? new U080F() : new VI3TfJlk();
        } else {
            u080f = vVpVRy;
        }
        this(function0, nUIvmoc, str, view, lNd998w, gyx10a, uuid, u080f);
    }

    private final Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> getContent() {
        return (Function2) this.content.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Jg4Z0Io9 getParentLayoutCoordinates() {
        return (Jg4Z0Io9) this.parentLayoutCoordinates.getValue();
    }

    private final void setContent(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
        this.content.setValue(function2);
    }

    private final void setParentLayoutCoordinates(Jg4Z0Io9 jg4Z0Io9) {
        this.parentLayoutCoordinates.setValue(jg4Z0Io9);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-857613600);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-857613600, i11, -1, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:572)");
            }
            getContent().invoke(sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(i10));
        }
    }

    public final WindowManager.LayoutParams dUI84() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = RFQ3AA8.rjljd6i(this.properties, RFQ3AA8.zPJpxWz(this.composeView));
        layoutParams.type = 1002;
        layoutParams.token = this.composeView.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.composeView.getContext().getResources().getString(androidx.compose.ui.U080F.default_popup_window_title));
        return layoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (event.getKeyCode() == 4 && this.properties.eszJ2B0a()) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(event);
            }
            if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(event, this);
                }
                return true;
            }
            if (event.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(event) && !event.isCanceled()) {
                Function0 function0 = this.onDismissRequest;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(event);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.canCalculatePosition.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: getParams$ui_release, reason: from getter */
    public final WindowManager.LayoutParams getParams() {
        return this.params;
    }

    public final fxz8mb.AXWzg4r getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final fxz8mb.NUIvmoc m284getPopupContentSizebOM6tXw() {
        return (fxz8mb.NUIvmoc) this.popupContentSize.getValue();
    }

    public final Gyx10a getPositionProvider() {
        return this.positionProvider;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    @Override // androidx.compose.ui.platform.CkUmZ9
    public /* bridge */ /* synthetic */ View getViewRoot() {
        return super.getViewRoot();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnLayout$ui_release(boolean changed, int left, int top, int right, int bottom) {
        View childAt;
        super.internalOnLayout$ui_release(changed, left, top, right, bottom);
        if (this.properties.osx7Pl0E() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.params.width = childAt.getMeasuredWidth();
        this.params.height = childAt.getMeasuredHeight();
        this.popupLayoutHelper.eszJ2B0a(this.windowManager, this, this.params);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnMeasure$ui_release(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.properties.osx7Pl0E()) {
            super.internalOnMeasure$ui_release(widthMeasureSpec, heightMeasureSpec);
        } else {
            super.internalOnMeasure$ui_release(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
        }
    }

    public final void jAM6dcNA() {
        fxz8mb.NUIvmoc nUIvmocM284getPopupContentSizebOM6tXw;
        fxz8mb.VI3TfJlk vI3TfJlk = this.parentBounds;
        if (vI3TfJlk == null || (nUIvmocM284getPopupContentSizebOM6tXw = m284getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long jZPJpxWz = nUIvmocM284getPopupContentSizebOM6tXw.zPJpxWz();
        Rect rect = this.previousWindowVisibleFrame;
        this.popupLayoutHelper.eLbhX59K(this.composeView, rect);
        fxz8mb.VI3TfJlk vI3TfJlkQLLw0g = RFQ3AA8.qLLw0g(rect);
        long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(vI3TfJlkQLLw0g.qLLw0g(), vI3TfJlkQLLw0g.ivfTYNl());
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        this.snapshotStateObserver.yxejkub(this, aunfN, new GU39Hcg(longRef, this, vI3TfJlk, jEszJ2B0a, jZPJpxWz));
        this.params.x = fxz8mb.SFMiYa.zPJpxWz(longRef.element);
        this.params.y = fxz8mb.SFMiYa.qLLw0g(longRef.element);
        if (this.properties.eLbhX59K()) {
            this.popupLayoutHelper.aXYSYCVY(this, fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a));
        }
        this.popupLayoutHelper.eszJ2B0a(this.windowManager, this, this.params);
    }

    public final void mTWLV(Jg4Z0Io9 parentLayoutCoordinates) {
        setParentLayoutCoordinates(parentLayoutCoordinates);
        yxejkub();
    }

    public final void oZ7qYn() {
        ROakya.aXYSYCVY(this, null);
        this.windowManager.removeViewImmediate(this);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.snapshotStateObserver.rtsRj();
        rjljd6i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.snapshotStateObserver.oyaOvpOs();
        this.snapshotStateObserver.zPJpxWz();
        zPJpxWz();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.properties.aXYSYCVY()) {
            return super.onTouchEvent(event);
        }
        if (event != null && event.getAction() == 0 && (event.getX() < 0.0f || event.getX() >= getWidth() || event.getY() < 0.0f || event.getY() >= getHeight())) {
            Function0 function0 = this.onDismissRequest;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (event == null || event.getAction() != 4) {
            return super.onTouchEvent(event);
        }
        Function0 function1 = this.onDismissRequest;
        if (function1 != null) {
            function1.invoke();
        }
        return true;
    }

    public final void q1ORKN() {
        this.windowManager.addView(this, this.params);
    }

    public final void qLLw0g() {
        int[] iArr = this.locationOnScreen;
        int i10 = iArr[0];
        int i11 = iArr[1];
        this.composeView.getLocationOnScreen(iArr);
        int[] iArr2 = this.locationOnScreen;
        if (i10 == iArr2[0] && i11 == iArr2[1]) {
            return;
        }
        yxejkub();
    }

    public final void rJCQt16(NUIvmoc properties) {
        if (Intrinsics.areEqual(this.properties, properties)) {
            return;
        }
        if (properties.osx7Pl0E() && !this.properties.osx7Pl0E()) {
            WindowManager.LayoutParams layoutParams = this.params;
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        this.properties = properties;
        this.params.flags = RFQ3AA8.rjljd6i(properties, RFQ3AA8.zPJpxWz(this.composeView));
        this.popupLayoutHelper.eszJ2B0a(this.windowManager, this, this.params);
    }

    public final void rjljd6i() {
        if (!this.properties.eszJ2B0a() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.backCallback == null) {
            this.backCallback = androidx.compose.ui.window.XbU7b.aXYSYCVY(this.onDismissRequest);
        }
        androidx.compose.ui.window.XbU7b.zDWsfFRp(this, this.backCallback);
    }

    public final void setParentLayoutDirection(fxz8mb.AXWzg4r aXWzg4r) {
        this.parentLayoutDirection = aXWzg4r;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m285setPopupContentSizefhxjrPA(fxz8mb.NUIvmoc nUIvmoc) {
        this.popupContentSize.setValue(nUIvmoc);
    }

    public final void setPositionProvider(Gyx10a gyx10a) {
        this.positionProvider = gyx10a;
    }

    public final void setTestTag(String str) {
        this.testTag = str;
    }

    public final void uTIfLNK0(fxz8mb.AXWzg4r layoutDirection) {
        int i10 = N1vNRFSd.eszJ2B0a[layoutDirection.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i11);
    }

    public final void uYRSwDm(Function0 onDismissRequest, NUIvmoc properties, String testTag, fxz8mb.AXWzg4r layoutDirection) {
        this.onDismissRequest = onDismissRequest;
        this.testTag = testTag;
        rJCQt16(properties);
        uTIfLNK0(layoutDirection);
    }

    public final void yxejkub() {
        Jg4Z0Io9 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.oyaOvpOs()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jAXYSYCVY = parentLayoutCoordinates.aXYSYCVY();
            long jOsx7Pl0E = XR9Xco.osx7Pl0E(parentLayoutCoordinates);
            fxz8mb.VI3TfJlk vI3TfJlkEszJ2B0a = fxz8mb.Gyx10a.eszJ2B0a(fxz8mb.U080F.eszJ2B0a(Math.round(fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E)), Math.round(fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E))), jAXYSYCVY);
            if (Intrinsics.areEqual(vI3TfJlkEszJ2B0a, this.parentBounds)) {
                return;
            }
            this.parentBounds = vI3TfJlkEszJ2B0a;
            jAM6dcNA();
        }
    }

    public final void zPJpxWz() {
        if (Build.VERSION.SDK_INT >= 33) {
            androidx.compose.ui.window.XbU7b.ivfTYNl(this, this.backCallback);
        }
        this.backCallback = null;
    }

    public final void setContent(androidx.compose.runtime.O5Z56VT6 parent, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    public PopupLayout(Function0 function0, NUIvmoc nUIvmoc, String str, View view, fxz8mb.LNd998w lNd998w, Gyx10a gyx10a, UUID uuid, VVpVRy vVpVRy) {
        super(view.getContext(), null, 0, 6, null);
        this.onDismissRequest = function0;
        this.properties = nUIvmoc;
        this.testTag = str;
        this.composeView = view;
        this.popupLayoutHelper = vVpVRy;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.params = dUI84();
        this.positionProvider = gyx10a;
        this.parentLayoutDirection = fxz8mb.AXWzg4r.Ltr;
        this.popupContentSize = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.parentLayoutCoordinates = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.canCalculatePosition = SvaBAkIt.ivfTYNl(new XbU7b());
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(8);
        this.maxSupportedElevation = fQLLw0g;
        this.previousWindowVisibleFrame = new Rect();
        this.snapshotStateObserver = new RkdvoZ(new W7Cnq5());
        setId(R.id.content);
        ROakya.aXYSYCVY(this, ROakya.eszJ2B0a(view));
        CPitRVD.aXYSYCVY(this, CPitRVD.eszJ2B0a(view));
        sw8h7mi.SFMiYa.aXYSYCVY(this, sw8h7mi.SFMiYa.eszJ2B0a(view));
        setTag(androidx.compose.ui.SFMiYa.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(lNd998w.wsnPLH(fQLLw0g));
        setOutlineProvider(new MY3jR());
        this.content = AWBQ0Hz.ivfTYNl(androidx.compose.ui.window.GU39Hcg.eszJ2B0a.eszJ2B0a(), null, 2, null);
        this.locationOnScreen = new int[2];
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    @Override // androidx.compose.ui.platform.CkUmZ9
    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int layoutDirection) {
    }
}
