package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.graphics.IDClkQ0;
import androidx.compose.ui.node.Kuh1mAB7;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.style.AXWzg4r;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0096\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106R\"\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010;R*\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00104R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/text/modifiers/HicDZW;", "Landroidx/compose/ui/text/LNd998w;", "text", "Landroidx/compose/ui/text/ZTkvew3;", "style", "Landroidx/compose/ui/text/font/VI3TfJlk$AAnYcst;", "fontFamilyResolver", "Lkotlin/Function1;", "Landroidx/compose/ui/text/QLaNltKD;", "", "onTextLayout", "Landroidx/compose/ui/text/style/AXWzg4r;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Landroidx/compose/ui/text/LNd998w$RFQ3AA8;", "Landroidx/compose/ui/text/IMpOqqn;", "placeholders", "Lfu36n3/HicDZW;", "onPlaceholderLayout", "Landroidx/compose/foundation/text/modifiers/GU39Hcg;", "selectionController", "Landroidx/compose/ui/graphics/IDClkQ0;", "color", "Landroidx/compose/foundation/text/modifiers/HicDZW$MY3jR;", "onShowTranslation", "<init>", "(Landroidx/compose/ui/text/LNd998w;Landroidx/compose/ui/text/ZTkvew3;Landroidx/compose/ui/text/font/VI3TfJlk$AAnYcst;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/GU39Hcg;Landroidx/compose/ui/graphics/IDClkQ0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "q1ORKN", "()Landroidx/compose/foundation/text/modifiers/HicDZW;", "node", "uTIfLNK0", "(Landroidx/compose/foundation/text/modifiers/HicDZW;)V", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "()I", "zDWsfFRp", "Landroidx/compose/ui/text/LNd998w;", "ivfTYNl", "Landroidx/compose/ui/text/ZTkvew3;", "osx7Pl0E", "Landroidx/compose/ui/text/font/VI3TfJlk$AAnYcst;", "dUI84", "Lkotlin/jvm/functions/Function1;", "oZ7qYn", "I", "rjljd6i", "Z", "zPJpxWz", "qLLw0g", "Ljava/util/List;", "uYRSwDm", "Landroidx/compose/foundation/text/modifiers/GU39Hcg;", "yxejkub", "Landroidx/compose/ui/graphics/IDClkQ0;", "mTWLV", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextAnnotatedStringElement extends Kuh1mAB7 {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final Function1 onTextLayout;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final ZTkvew3 style;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    public final Function1 onShowTranslation;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final int overflow;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final VI3TfJlk.AAnYcst fontFamilyResolver;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    public final List placeholders;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public final int minLines;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final boolean softWrap;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    public final Function1 onPlaceholderLayout;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    public final GU39Hcg selectionController;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    public final IDClkQ0 color;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final androidx.compose.ui.text.LNd998w text;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public final int maxLines;

    public /* synthetic */ TextAnnotatedStringElement(androidx.compose.ui.text.LNd998w lNd998w, ZTkvew3 zTkvew3, VI3TfJlk.AAnYcst aAnYcst, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function2, GU39Hcg gU39Hcg, IDClkQ0 iDClkQ0, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, zTkvew3, aAnYcst, function1, i10, z10, i11, i12, list, function2, gU39Hcg, iDClkQ0, function3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) other;
        return Intrinsics.areEqual(this.color, textAnnotatedStringElement.color) && Intrinsics.areEqual(this.text, textAnnotatedStringElement.text) && Intrinsics.areEqual(this.style, textAnnotatedStringElement.style) && Intrinsics.areEqual(this.placeholders, textAnnotatedStringElement.placeholders) && Intrinsics.areEqual(this.fontFamilyResolver, textAnnotatedStringElement.fontFamilyResolver) && this.onTextLayout == textAnnotatedStringElement.onTextLayout && this.onShowTranslation == textAnnotatedStringElement.onShowTranslation && AXWzg4r.ivfTYNl(this.overflow, textAnnotatedStringElement.overflow) && this.softWrap == textAnnotatedStringElement.softWrap && this.maxLines == textAnnotatedStringElement.maxLines && this.minLines == textAnnotatedStringElement.minLines && this.onPlaceholderLayout == textAnnotatedStringElement.onPlaceholderLayout && Intrinsics.areEqual(this.selectionController, textAnnotatedStringElement.selectionController);
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.style.hashCode()) * 31) + this.fontFamilyResolver.hashCode()) * 31;
        Function1 function1 = this.onTextLayout;
        int iHashCode2 = (((((((((iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31) + AXWzg4r.osx7Pl0E(this.overflow)) * 31) + Boolean.hashCode(this.softWrap)) * 31) + this.maxLines) * 31) + this.minLines) * 31;
        List list = this.placeholders;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.onPlaceholderLayout;
        int iHashCode4 = (((iHashCode3 + (function2 != null ? function2.hashCode() : 0)) * 31) + 0) * 31;
        IDClkQ0 iDClkQ0 = this.color;
        int iHashCode5 = (iHashCode4 + (iDClkQ0 != null ? iDClkQ0.hashCode() : 0)) * 31;
        Function1 function3 = this.onShowTranslation;
        return iHashCode5 + (function3 != null ? function3.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public HicDZW zDWsfFRp() {
        return new HicDZW(this.text, this.style, this.fontFamilyResolver, this.onTextLayout, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, this.onPlaceholderLayout, this.selectionController, this.color, this.onShowTranslation, null);
    }

    @Override // androidx.compose.ui.node.Kuh1mAB7
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void qLLw0g(HicDZW node) {
        node.j7Fl83(node.pOWyalWZ(this.color, this.style), node.hLnhOuCL(this.text), node.cSLNcU(this.style, this.placeholders, this.minLines, this.maxLines, this.softWrap, this.fontFamilyResolver, this.overflow), node.rjEcYLh(this.onTextLayout, this.onPlaceholderLayout, this.selectionController, this.onShowTranslation));
    }

    public TextAnnotatedStringElement(androidx.compose.ui.text.LNd998w lNd998w, ZTkvew3 zTkvew3, VI3TfJlk.AAnYcst aAnYcst, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function2, GU39Hcg gU39Hcg, IDClkQ0 iDClkQ0, Function1 function3) {
        this.text = lNd998w;
        this.style = zTkvew3;
        this.fontFamilyResolver = aAnYcst;
        this.onTextLayout = function1;
        this.overflow = i10;
        this.softWrap = z10;
        this.maxLines = i11;
        this.minLines = i12;
        this.placeholders = list;
        this.onPlaceholderLayout = function2;
        this.selectionController = gU39Hcg;
        this.color = iDClkQ0;
        this.onShowTranslation = function3;
    }
}
