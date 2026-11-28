package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.node.GMtmhHQ;
import androidx.compose.ui.node.Kuh1mAB7;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/ui/draw/VI3TfJlk;", "Landroidx/compose/ui/graphics/painter/LNd998w;", "painter", "", "sizeToIntrinsics", "Landroidx/compose/ui/RFQ3AA8;", "alignment", "Landroidx/compose/ui/layout/Lx1jI;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/CpUzy;", "colorFilter", "<init>", "(Landroidx/compose/ui/graphics/painter/LNd998w;ZLandroidx/compose/ui/RFQ3AA8;Landroidx/compose/ui/layout/Lx1jI;FLandroidx/compose/ui/graphics/CpUzy;)V", "q1ORKN", "()Landroidx/compose/ui/draw/VI3TfJlk;", "node", "", "uTIfLNK0", "(Landroidx/compose/ui/draw/VI3TfJlk;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/ui/graphics/painter/LNd998w;", "getPainter", "()Landroidx/compose/ui/graphics/painter/LNd998w;", "ivfTYNl", "Z", "getSizeToIntrinsics", "()Z", "osx7Pl0E", "Landroidx/compose/ui/RFQ3AA8;", "getAlignment", "()Landroidx/compose/ui/RFQ3AA8;", "dUI84", "Landroidx/compose/ui/layout/Lx1jI;", "getContentScale", "()Landroidx/compose/ui/layout/Lx1jI;", "oZ7qYn", "F", "getAlpha", "()F", "rjljd6i", "Landroidx/compose/ui/graphics/CpUzy;", "getColorFilter", "()Landroidx/compose/ui/graphics/CpUzy;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class PainterElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    public final androidx.compose.ui.layout.Lx1jI contentScale;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public final boolean sizeToIntrinsics;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    public final float alpha;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public final androidx.compose.ui.RFQ3AA8 alignment;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    public final CpUzy colorFilter;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final androidx.compose.ui.graphics.painter.LNd998w painter;

    public PainterElement(androidx.compose.ui.graphics.painter.LNd998w lNd998w, boolean z10, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy) {
        this.painter = lNd998w;
        this.sizeToIntrinsics = z10;
        this.alignment = rfq3aa8;
        this.contentScale = lx1jI;
        this.alpha = f10;
        this.colorFilter = cpUzy;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) other;
        return Intrinsics.areEqual(this.painter, painterElement.painter) && this.sizeToIntrinsics == painterElement.sizeToIntrinsics && Intrinsics.areEqual(this.alignment, painterElement.alignment) && Intrinsics.areEqual(this.contentScale, painterElement.contentScale) && Float.compare(this.alpha, painterElement.alpha) == 0 && Intrinsics.areEqual(this.colorFilter, painterElement.colorFilter);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.painter.hashCode() * 31) + Boolean.hashCode(this.sizeToIntrinsics)) * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        CpUzy cpUzy = this.colorFilter;
        return iHashCode + (cpUzy == null ? 0 : cpUzy.hashCode());
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk zDWsfFRp() {
        return new VI3TfJlk(this.painter, this.sizeToIntrinsics, this.alignment, this.contentScale, this.alpha, this.colorFilter);
    }

    public String toString() {
        return "PainterElement(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(VI3TfJlk node) {
        boolean zYgu2r = node.ygu2r();
        boolean z10 = this.sizeToIntrinsics;
        boolean z11 = zYgu2r != z10 || (z10 && !fu36n3.VVpVRy.osx7Pl0E(node.aJzbOa5L().oZ7qYn(), this.painter.oZ7qYn()));
        node.lfkSI(this.painter);
        node.nuVNgEgU(this.sizeToIntrinsics);
        node.j7Fl83(this.alignment);
        node.rFPiQv6(this.contentScale);
        node.eLbhX59K(this.alpha);
        node.ywA25jds(this.colorFilter);
        if (z11) {
            GMtmhHQ.aXYSYCVY(node);
        }
        androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(node);
    }
}
