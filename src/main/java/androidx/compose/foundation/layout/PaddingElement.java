package androidx.compose.foundation.layout;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BP\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R(\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R(\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00066"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/layout/TPlO3;", "Lfxz8mb/GU39Hcg;", "start", SFConstants.TOP, "end", "bottom", "", "rtlAware", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/MCUSO;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/foundation/layout/TPlO3;", "node", "uTIfLNK0", "(Landroidx/compose/foundation/layout/TPlO3;)V", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "F", "getStart-D9Ej5fM", "()F", "setStart-0680j_4", "(F)V", "ivfTYNl", "getTop-D9Ej5fM", "setTop-0680j_4", "osx7Pl0E", "getEnd-D9Ej5fM", "setEnd-0680j_4", "dUI84", "getBottom-D9Ej5fM", "setBottom-0680j_4", "oZ7qYn", "Z", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "rjljd6i", "Lkotlin/jvm/functions/Function1;", "getInspectorInfo", "()Lkotlin/jvm/functions/Function1;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PaddingElement extends androidx.compose.ui.node.Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public float bottom;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public float top;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public boolean rtlAware;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public float end;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final Function1 inspectorInfo;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public float start;

    public /* synthetic */ PaddingElement(float f10, float f11, float f12, float f13, boolean z10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10, function1);
    }

    public boolean equals(Object other) {
        PaddingElement paddingElement = other instanceof PaddingElement ? (PaddingElement) other : null;
        return paddingElement != null && fxz8mb.GU39Hcg.uTIfLNK0(this.start, paddingElement.start) && fxz8mb.GU39Hcg.uTIfLNK0(this.top, paddingElement.top) && fxz8mb.GU39Hcg.uTIfLNK0(this.end, paddingElement.end) && fxz8mb.GU39Hcg.uTIfLNK0(this.bottom, paddingElement.bottom) && this.rtlAware == paddingElement.rtlAware;
    }

    public int hashCode() {
        return (((((((fxz8mb.GU39Hcg.uYRSwDm(this.start) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.top)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.end)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.bottom)) * 31) + Boolean.hashCode(this.rtlAware);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public TPlO3 zDWsfFRp() {
        return new TPlO3(this.start, this.top, this.end, this.bottom, this.rtlAware, null);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(TPlO3 node) {
        node.xtQACAHT(this.start);
        node.j7Fl83(this.top);
        node.ytuWpJ(this.end);
        node.mpAwBV(this.bottom);
        node.mtvoSHYx(this.rtlAware);
    }

    public PaddingElement(float f10, float f11, float f12, float f13, boolean z10, Function1 function1) {
        this.start = f10;
        this.top = f11;
        this.end = f12;
        this.bottom = f13;
        this.rtlAware = z10;
        this.inspectorInfo = function1;
        if (f10 >= 0.0f || fxz8mb.GU39Hcg.uTIfLNK0(f10, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K())) {
            float f14 = this.top;
            if (f14 >= 0.0f || fxz8mb.GU39Hcg.uTIfLNK0(f14, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K())) {
                float f15 = this.end;
                if (f15 >= 0.0f || fxz8mb.GU39Hcg.uTIfLNK0(f15, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K())) {
                    float f16 = this.bottom;
                    if (f16 >= 0.0f || fxz8mb.GU39Hcg.uTIfLNK0(f16, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K())) {
                        return;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Padding must be non-negative");
    }
}
