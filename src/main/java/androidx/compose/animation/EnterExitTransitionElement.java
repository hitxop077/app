package androidx.compose.animation;

import androidx.compose.animation.core.ROakya;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b+\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R:\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R:\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\b\u0013\u0010F\"\u0004\bG\u0010HR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006O"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/animation/XR9Xco;", "Landroidx/compose/animation/core/ROakya;", "Landroidx/compose/animation/AXWzg4r;", "transition", "Landroidx/compose/animation/core/ROakya$MY3jR;", "Lfxz8mb/NUIvmoc;", "Landroidx/compose/animation/core/SFMiYa;", "sizeAnimation", "Lfxz8mb/SFMiYa;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/H8UuVVi;", "enter", "Landroidx/compose/animation/RkdvoZ;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Landroidx/compose/animation/GMtmhHQ;", "graphicsLayerBlock", "<init>", "(Landroidx/compose/animation/core/ROakya;Landroidx/compose/animation/core/ROakya$MY3jR;Landroidx/compose/animation/core/ROakya$MY3jR;Landroidx/compose/animation/core/ROakya$MY3jR;Landroidx/compose/animation/H8UuVVi;Landroidx/compose/animation/RkdvoZ;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/GMtmhHQ;)V", "q1ORKN", "()Landroidx/compose/animation/XR9Xco;", "node", "", "uTIfLNK0", "(Landroidx/compose/animation/XR9Xco;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/animation/core/ROakya;", "getTransition", "()Landroidx/compose/animation/core/ROakya;", "ivfTYNl", "Landroidx/compose/animation/core/ROakya$MY3jR;", "getSizeAnimation", "()Landroidx/compose/animation/core/ROakya$MY3jR;", "setSizeAnimation", "(Landroidx/compose/animation/core/ROakya$MY3jR;)V", "osx7Pl0E", "getOffsetAnimation", "setOffsetAnimation", "dUI84", "getSlideAnimation", "setSlideAnimation", "oZ7qYn", "Landroidx/compose/animation/H8UuVVi;", "getEnter", "()Landroidx/compose/animation/H8UuVVi;", "setEnter", "(Landroidx/compose/animation/H8UuVVi;)V", "rjljd6i", "Landroidx/compose/animation/RkdvoZ;", "getExit", "()Landroidx/compose/animation/RkdvoZ;", "setExit", "(Landroidx/compose/animation/RkdvoZ;)V", "zPJpxWz", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "setEnabled", "(Lkotlin/jvm/functions/Function0;)V", "qLLw0g", "Landroidx/compose/animation/GMtmhHQ;", "getGraphicsLayerBlock", "()Landroidx/compose/animation/GMtmhHQ;", "setGraphicsLayerBlock", "(Landroidx/compose/animation/GMtmhHQ;)V", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class EnterExitTransitionElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    public ROakya.MY3jR slideAnimation;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public ROakya.MY3jR sizeAnimation;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    public H8UuVVi enter;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public ROakya.MY3jR offsetAnimation;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    public GMtmhHQ graphicsLayerBlock;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    public RkdvoZ exit;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final ROakya transition;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    public Function0 isEnabled;

    public EnterExitTransitionElement(ROakya rOakya, ROakya.MY3jR mY3jR, ROakya.MY3jR mY3jR2, ROakya.MY3jR mY3jR3, H8UuVVi h8UuVVi, RkdvoZ rkdvoZ, Function0 function0, GMtmhHQ gMtmhHQ) {
        this.transition = rOakya;
        this.sizeAnimation = mY3jR;
        this.offsetAnimation = mY3jR2;
        this.slideAnimation = mY3jR3;
        this.enter = h8UuVVi;
        this.exit = rkdvoZ;
        this.isEnabled = function0;
        this.graphicsLayerBlock = gMtmhHQ;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) other;
        return Intrinsics.areEqual(this.transition, enterExitTransitionElement.transition) && Intrinsics.areEqual(this.sizeAnimation, enterExitTransitionElement.sizeAnimation) && Intrinsics.areEqual(this.offsetAnimation, enterExitTransitionElement.offsetAnimation) && Intrinsics.areEqual(this.slideAnimation, enterExitTransitionElement.slideAnimation) && Intrinsics.areEqual(this.enter, enterExitTransitionElement.enter) && Intrinsics.areEqual(this.exit, enterExitTransitionElement.exit) && Intrinsics.areEqual(this.isEnabled, enterExitTransitionElement.isEnabled) && Intrinsics.areEqual(this.graphicsLayerBlock, enterExitTransitionElement.graphicsLayerBlock);
    }

    public int hashCode() {
        int iHashCode = this.transition.hashCode() * 31;
        ROakya.MY3jR mY3jR = this.sizeAnimation;
        int iHashCode2 = (iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        ROakya.MY3jR mY3jR2 = this.offsetAnimation;
        int iHashCode3 = (iHashCode2 + (mY3jR2 == null ? 0 : mY3jR2.hashCode())) * 31;
        ROakya.MY3jR mY3jR3 = this.slideAnimation;
        return ((((((((iHashCode3 + (mY3jR3 != null ? mY3jR3.hashCode() : 0)) * 31) + this.enter.hashCode()) * 31) + this.exit.hashCode()) * 31) + this.isEnabled.hashCode()) * 31) + this.graphicsLayerBlock.hashCode();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public XR9Xco zDWsfFRp() {
        return new XR9Xco(this.transition, this.sizeAnimation, this.offsetAnimation, this.slideAnimation, this.enter, this.exit, this.isEnabled, this.graphicsLayerBlock);
    }

    public String toString() {
        return "EnterExitTransitionElement(transition=" + this.transition + ", sizeAnimation=" + this.sizeAnimation + ", offsetAnimation=" + this.offsetAnimation + ", slideAnimation=" + this.slideAnimation + ", enter=" + this.enter + ", exit=" + this.exit + ", isEnabled=" + this.isEnabled + ", graphicsLayerBlock=" + this.graphicsLayerBlock + ')';
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(XR9Xco node) {
        node.nuVNgEgU(this.transition);
        node.rFPiQv6(this.sizeAnimation);
        node.ywA25jds(this.offsetAnimation);
        node.lfkSI(this.slideAnimation);
        node.ytuWpJ(this.enter);
        node.mtvoSHYx(this.exit);
        node.mpAwBV(this.isEnabled);
        node.xtQACAHT(this.graphicsLayerBlock);
    }
}
