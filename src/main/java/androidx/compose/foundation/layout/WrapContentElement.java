package androidx.compose.foundation.layout;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/layout/HUx1xD;", "Landroidx/compose/foundation/layout/Jg4Z0Io9;", "direction", "", "unbounded", "Lkotlin/Function2;", "Lfxz8mb/NUIvmoc;", "Lfxz8mb/AXWzg4r;", "Lfxz8mb/SFMiYa;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/Jg4Z0Io9;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "q1ORKN", "()Landroidx/compose/foundation/layout/HUx1xD;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/layout/HUx1xD;)V", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "zDWsfFRp", "Landroidx/compose/foundation/layout/Jg4Z0Io9;", "ivfTYNl", "Z", "osx7Pl0E", "Lkotlin/jvm/functions/Function2;", "dUI84", "Ljava/lang/Object;", "oZ7qYn", "Ljava/lang/String;", "rjljd6i", "MY3jR", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class WrapContentElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final Object align;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final boolean unbounded;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final String inspectorName;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final Function2 alignmentCallback;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final Jg4Z0Io9 direction;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function2 {
            final /* synthetic */ androidx.compose.ui.RFQ3AA8 $align;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.ui.RFQ3AA8 rfq3aa8) {
                super(2);
                this.$align = rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return fxz8mb.SFMiYa.aXYSYCVY(m85invoke5SAbXVA(((fxz8mb.NUIvmoc) obj).zPJpxWz(), (fxz8mb.AXWzg4r) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m85invoke5SAbXVA(long j10, fxz8mb.AXWzg4r aXWzg4r) {
                return this.$align.eszJ2B0a(fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a(), j10, aXWzg4r);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0357MY3jR extends Lambda implements Function2 {
            final /* synthetic */ androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 $align;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0357MY3jR(androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8) {
                super(2);
                this.$align = interfaceC0503RFQ3AA8;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return fxz8mb.SFMiYa.aXYSYCVY(m86invoke5SAbXVA(((fxz8mb.NUIvmoc) obj).zPJpxWz(), (fxz8mb.AXWzg4r) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m86invoke5SAbXVA(long j10, fxz8mb.AXWzg4r aXWzg4r) {
                return fxz8mb.U080F.eszJ2B0a(0, this.$align.eszJ2B0a(0, fxz8mb.NUIvmoc.osx7Pl0E(j10)));
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$MY3jR$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function2 {
            final /* synthetic */ androidx.compose.ui.RFQ3AA8.AAnYcst $align;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst) {
                super(2);
                this.$align = aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return fxz8mb.SFMiYa.aXYSYCVY(m87invoke5SAbXVA(((fxz8mb.NUIvmoc) obj).zPJpxWz(), (fxz8mb.AXWzg4r) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m87invoke5SAbXVA(long j10, fxz8mb.AXWzg4r aXWzg4r) {
                return fxz8mb.U080F.eszJ2B0a(this.$align.eszJ2B0a(0, fxz8mb.NUIvmoc.dUI84(j10), aXWzg4r), 0);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WrapContentElement aXYSYCVY(androidx.compose.ui.RFQ3AA8 rfq3aa8, boolean z10) {
            return new WrapContentElement(Jg4Z0Io9.Both, z10, new AAnYcst(rfq3aa8), rfq3aa8, "wrapContentSize");
        }

        public final WrapContentElement eLbhX59K(androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, boolean z10) {
            return new WrapContentElement(Jg4Z0Io9.Horizontal, z10, new RFQ3AA8(aAnYcst), aAnYcst, "wrapContentWidth");
        }

        public final WrapContentElement eszJ2B0a(androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, boolean z10) {
            return new WrapContentElement(Jg4Z0Io9.Vertical, z10, new C0357MY3jR(interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, "wrapContentHeight");
        }

        public Companion() {
        }
    }

    public WrapContentElement(Jg4Z0Io9 jg4Z0Io9, boolean z10, Function2 function2, Object obj, String str) {
        this.direction = jg4Z0Io9;
        this.unbounded = z10;
        this.alignmentCallback = function2;
        this.align = obj;
        this.inspectorName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || WrapContentElement.class != other.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) other;
        return this.direction == wrapContentElement.direction && this.unbounded == wrapContentElement.unbounded && Intrinsics.areEqual(this.align, wrapContentElement.align);
    }

    public int hashCode() {
        return (((this.direction.hashCode() * 31) + Boolean.hashCode(this.unbounded)) * 31) + this.align.hashCode();
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public HUx1xD zDWsfFRp() {
        return new HUx1xD(this.direction, this.unbounded, this.alignmentCallback);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(HUx1xD node) {
        node.ygu2r(this.direction);
        node.mpAwBV(this.unbounded);
        node.aJzbOa5L(this.alignmentCallback);
    }
}
