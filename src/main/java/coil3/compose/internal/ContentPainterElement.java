package coil3.compose.internal;

import aa9a0.XbU7b;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.JyjRhy;
import androidx.compose.ui.layout.Lx1jI;
import androidx.compose.ui.node.GMtmhHQ;
import androidx.compose.ui.node.Kuh1mAB7;
import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.node.O5Z56VT6;
import coil3.NUIvmoc;
import coil3.compose.GU39Hcg;
import coil3.compose.JQAVH;
import coil3.compose.N1vNRFSd;
import coil3.compose.RFQ3AA8;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import fu36n3.VVpVRy;
import hz7t3r41.LNd998w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010=R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010>R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcoil3/compose/internal/ContentPainterElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Lhz7t3r41/LNd998w;", "Laa9a0/XbU7b;", "request", "Lcoil3/NUIvmoc;", "imageLoader", "Lcoil3/compose/RFQ3AA8;", "modelEqualityDelegate", "Lkotlin/Function1;", "Lcoil3/compose/N1vNRFSd$RFQ3AA8;", "transform", "", "onState", "Landroidx/compose/ui/graphics/JyjRhy;", "filterQuality", "Landroidx/compose/ui/RFQ3AA8;", "alignment", "Landroidx/compose/ui/layout/Lx1jI;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/CpUzy;", "colorFilter", "", "clipToBounds", "Lcoil3/compose/GU39Hcg;", "previewHandler", "", "contentDescription", "<init>", "(Laa9a0/XbU7b;Lcoil3/NUIvmoc;Lcoil3/compose/RFQ3AA8;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILandroidx/compose/ui/RFQ3AA8;Landroidx/compose/ui/layout/Lx1jI;FLandroidx/compose/ui/graphics/CpUzy;ZLcoil3/compose/GU39Hcg;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Lhz7t3r41/LNd998w;", "node", "uTIfLNK0", "(Lhz7t3r41/LNd998w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Laa9a0/XbU7b;", "ivfTYNl", "Lcoil3/NUIvmoc;", "osx7Pl0E", "Lcoil3/compose/RFQ3AA8;", "dUI84", "Lkotlin/jvm/functions/Function1;", "oZ7qYn", "rjljd6i", "I", "zPJpxWz", "Landroidx/compose/ui/RFQ3AA8;", "qLLw0g", "Landroidx/compose/ui/layout/Lx1jI;", "F", "Landroidx/compose/ui/graphics/CpUzy;", "uYRSwDm", "Z", "yxejkub", "Lcoil3/compose/GU39Hcg;", "mTWLV", "Ljava/lang/String;", "coil-compose-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContentPainterElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    public final Function1 transform;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    public final NUIvmoc imageLoader;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    public final Function1 onState;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    public final RFQ3AA8 modelEqualityDelegate;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata and from toString */
    public final float alpha;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    public final Lx1jI contentScale;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    public final int filterQuality;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata and from toString */
    public final CpUzy colorFilter;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata and from toString */
    public final boolean clipToBounds;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata and from toString */
    public final GU39Hcg previewHandler;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    public final XbU7b request;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    public final androidx.compose.ui.RFQ3AA8 alignment;

    public /* synthetic */ ContentPainterElement(XbU7b xbU7b, NUIvmoc nUIvmoc, RFQ3AA8 rfq3aa8, Function1 function1, Function1 function2, int i10, androidx.compose.ui.RFQ3AA8 rfq3aa9, Lx1jI lx1jI, float f10, CpUzy cpUzy, boolean z10, GU39Hcg gU39Hcg, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(xbU7b, nUIvmoc, rfq3aa8, function1, function2, i10, rfq3aa9, lx1jI, f10, cpUzy, z10, gU39Hcg, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) other;
        return Intrinsics.areEqual(this.request, contentPainterElement.request) && Intrinsics.areEqual(this.imageLoader, contentPainterElement.imageLoader) && Intrinsics.areEqual(this.modelEqualityDelegate, contentPainterElement.modelEqualityDelegate) && Intrinsics.areEqual(this.transform, contentPainterElement.transform) && Intrinsics.areEqual(this.onState, contentPainterElement.onState) && JyjRhy.zDWsfFRp(this.filterQuality, contentPainterElement.filterQuality) && Intrinsics.areEqual(this.alignment, contentPainterElement.alignment) && Intrinsics.areEqual(this.contentScale, contentPainterElement.contentScale) && Float.compare(this.alpha, contentPainterElement.alpha) == 0 && Intrinsics.areEqual(this.colorFilter, contentPainterElement.colorFilter) && this.clipToBounds == contentPainterElement.clipToBounds && Intrinsics.areEqual(this.previewHandler, contentPainterElement.previewHandler) && Intrinsics.areEqual(this.contentDescription, contentPainterElement.contentDescription);
    }

    public int hashCode() {
        int iHashCode = ((((((this.request.hashCode() * 31) + this.imageLoader.hashCode()) * 31) + this.modelEqualityDelegate.hashCode()) * 31) + this.transform.hashCode()) * 31;
        Function1 function1 = this.onState;
        int iHashCode2 = (((((((((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + JyjRhy.ivfTYNl(this.filterQuality)) * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        CpUzy cpUzy = this.colorFilter;
        int iHashCode3 = (((iHashCode2 + (cpUzy == null ? 0 : cpUzy.hashCode())) * 31) + Boolean.hashCode(this.clipToBounds)) * 31;
        GU39Hcg gU39Hcg = this.previewHandler;
        int iHashCode4 = (iHashCode3 + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31;
        String str = this.contentDescription;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public LNd998w getNode() {
        N1vNRFSd.AAnYcst aAnYcst = new N1vNRFSd.AAnYcst(this.imageLoader, this.request, this.modelEqualityDelegate);
        N1vNRFSd n1vNRFSd = new N1vNRFSd(aAnYcst);
        n1vNRFSd.fk0tr(this.transform);
        n1vNRFSd.eTQUrp(this.onState);
        n1vNRFSd.c1pvtY(this.contentScale);
        n1vNRFSd.mK94T(this.filterQuality);
        n1vNRFSd.wtGiK9b(this.previewHandler);
        n1vNRFSd.z3luKc(aAnYcst);
        bk1xwvoq.GU39Hcg gU39HcgC1pvtY = this.request.c1pvtY();
        return new LNd998w(n1vNRFSd, this.alignment, this.contentScale, this.alpha, this.colorFilter, this.clipToBounds, this.contentDescription, gU39HcgC1pvtY instanceof JQAVH ? (JQAVH) gU39HcgC1pvtY : null);
    }

    public String toString() {
        return "ContentPainterElement(request=" + this.request + ", imageLoader=" + this.imageLoader + ", modelEqualityDelegate=" + this.modelEqualityDelegate + ", transform=" + this.transform + ", onState=" + this.onState + ", filterQuality=" + JyjRhy.osx7Pl0E(this.filterQuality) + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ", clipToBounds=" + this.clipToBounds + ", previewHandler=" + this.previewHandler + ", contentDescription=" + this.contentDescription + ")";
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(LNd998w node) {
        long jOZ7qYn = node.ytuWpJ().oZ7qYn();
        JQAVH jqavhYgu2r = node.ygu2r();
        N1vNRFSd.AAnYcst aAnYcst = new N1vNRFSd.AAnYcst(this.imageLoader, this.request, this.modelEqualityDelegate);
        N1vNRFSd n1vNRFSdYtuWpJ = node.ytuWpJ();
        n1vNRFSdYtuWpJ.fk0tr(this.transform);
        n1vNRFSdYtuWpJ.eTQUrp(this.onState);
        n1vNRFSdYtuWpJ.c1pvtY(this.contentScale);
        n1vNRFSdYtuWpJ.mK94T(this.filterQuality);
        n1vNRFSdYtuWpJ.wtGiK9b(this.previewHandler);
        n1vNRFSdYtuWpJ.z3luKc(aAnYcst);
        boolean zOsx7Pl0E = VVpVRy.osx7Pl0E(jOZ7qYn, n1vNRFSdYtuWpJ.oZ7qYn());
        node.j7Fl83(this.alignment);
        bk1xwvoq.GU39Hcg gU39HcgC1pvtY = this.request.c1pvtY();
        node.lfkSI(gU39HcgC1pvtY instanceof JQAVH ? (JQAVH) gU39HcgC1pvtY : null);
        node.xh7Miikf(this.contentScale);
        node.eLbhX59K(this.alpha);
        node.rFPiQv6(this.colorFilter);
        node.ywA25jds(this.clipToBounds);
        if (!Intrinsics.areEqual(node.mpAwBV(), this.contentDescription)) {
            node.nuVNgEgU(this.contentDescription);
            MCUSO.aXYSYCVY(node);
        }
        boolean zAreEqual = Intrinsics.areEqual(jqavhYgu2r, node.ygu2r());
        if (!zOsx7Pl0E || !zAreEqual) {
            GMtmhHQ.aXYSYCVY(node);
        }
        O5Z56VT6.eszJ2B0a(node);
    }

    public ContentPainterElement(XbU7b xbU7b, NUIvmoc nUIvmoc, RFQ3AA8 rfq3aa8, Function1 function1, Function1 function2, int i10, androidx.compose.ui.RFQ3AA8 rfq3aa9, Lx1jI lx1jI, float f10, CpUzy cpUzy, boolean z10, GU39Hcg gU39Hcg, String str) {
        this.request = xbU7b;
        this.imageLoader = nUIvmoc;
        this.modelEqualityDelegate = rfq3aa8;
        this.transform = function1;
        this.onState = function2;
        this.filterQuality = i10;
        this.alignment = rfq3aa9;
        this.contentScale = lx1jI;
        this.alpha = f10;
        this.colorFilter = cpUzy;
        this.clipToBounds = z10;
        this.previewHandler = gU39Hcg;
        this.contentDescription = str;
    }
}
