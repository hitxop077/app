package androidx.compose.ui.text;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.IvVqPzQ;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xml.sax.XMLReader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Html.TagHandler {
        @Override // android.text.Html.TagHandler
        public void handleTag(boolean z10, String str, Editable editable, XMLReader xMLReader) {
            if (xMLReader == null || editable == null || !z10 || !Intrinsics.areEqual(str, "ContentHandlerReplacementTag")) {
                return;
            }
            xMLReader.setContentHandler(new XbU7b(xMLReader.getContentHandler(), editable));
        }
    }

    public static final void aXYSYCVY(LNd998w.MY3jR mY3jR, Spanned spanned, YcaGN ycaGN, VVpVRy vVpVRy) {
        for (Object obj : spanned.getSpans(0, mY3jR.qLLw0g(), Object.class)) {
            long jAXYSYCVY = ECK8f.aXYSYCVY(spanned.getSpanStart(obj), spanned.getSpanEnd(obj));
            eszJ2B0a(mY3jR, obj, Kuh1mAB7.uYRSwDm(jAXYSYCVY), Kuh1mAB7.rjljd6i(jAXYSYCVY), ycaGN, vVpVRy);
        }
    }

    public static final LksRT6 dUI84(AlignmentSpan alignmentSpan) {
        int iOsx7Pl0E;
        Layout.Alignment alignment = alignmentSpan.getAlignment();
        int i10 = alignment == null ? -1 : AAnYcst.eszJ2B0a[alignment.ordinal()];
        if (i10 == 1) {
            iOsx7Pl0E = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E();
        } else if (i10 != 2) {
            iOsx7Pl0E = i10 != 3 ? androidx.compose.ui.text.style.JQAVH.aXYSYCVY.dUI84() : androidx.compose.ui.text.style.JQAVH.aXYSYCVY.aXYSYCVY();
        } else {
            iOsx7Pl0E = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
        }
        return new LksRT6(iOsx7Pl0E, 0, 0L, null, null, null, 0, 0, null, 510, null);
    }

    public static final LNd998w eLbhX59K(LNd998w.AAnYcst aAnYcst, String str, YcaGN ycaGN, VVpVRy vVpVRy) {
        return osx7Pl0E(wavr5b6k.AAnYcst.aXYSYCVY("<ContentHandlerReplacementTag />" + str, 63, null, eszJ2B0a), ycaGN, vVpVRy);
    }

    public static final void eszJ2B0a(LNd998w.MY3jR mY3jR, Object obj, int i10, int i11, YcaGN ycaGN, VVpVRy vVpVRy) {
        String url;
        if (obj instanceof AbsoluteSizeSpan) {
            return;
        }
        if (obj instanceof AlignmentSpan) {
            mY3jR.eLbhX59K(dUI84((AlignmentSpan) obj), i10, i11);
            return;
        }
        if (obj instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            mY3jR.aXYSYCVY(w7Cnq5.eszJ2B0a(), w7Cnq5.aXYSYCVY(), i10, i11);
            return;
        }
        if (obj instanceof BackgroundColorSpan) {
            mY3jR.zDWsfFRp(new EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, IvVqPzQ.aXYSYCVY(((BackgroundColorSpan) obj).getBackgroundColor()), (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 63487, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof ForegroundColorSpan) {
            mY3jR.zDWsfFRp(new EY5bX(IvVqPzQ.aXYSYCVY(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof RelativeSizeSpan) {
            mY3jR.zDWsfFRp(new EY5bX(0L, fxz8mb.XR9Xco.ivfTYNl(((RelativeSizeSpan) obj).getSizeChange()), (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65533, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof StrikethroughSpan) {
            mY3jR.zDWsfFRp(new EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.aXYSYCVY(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61439, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof StyleSpan) {
            EY5bX eY5bXOZ7qYn = oZ7qYn((StyleSpan) obj);
            if (eY5bXOZ7qYn != null) {
                mY3jR.zDWsfFRp(eY5bXOZ7qYn, i10, i11);
                return;
            }
            return;
        }
        if (obj instanceof SubscriptSpan) {
            mY3jR.zDWsfFRp(new EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, androidx.compose.ui.text.style.MY3jR.zDWsfFRp(androidx.compose.ui.text.style.MY3jR.aXYSYCVY.aXYSYCVY()), (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65279, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof SuperscriptSpan) {
            mY3jR.zDWsfFRp(new EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, androidx.compose.ui.text.style.MY3jR.zDWsfFRp(androidx.compose.ui.text.style.MY3jR.aXYSYCVY.eLbhX59K()), (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65279, (DefaultConstructorMarker) null), i10, i11);
            return;
        }
        if (obj instanceof TypefaceSpan) {
            mY3jR.zDWsfFRp(rjljd6i((TypefaceSpan) obj), i10, i11);
            return;
        }
        if (obj instanceof UnderlineSpan) {
            mY3jR.zDWsfFRp(new EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61439, (DefaultConstructorMarker) null), i10, i11);
        } else {
            if (!(obj instanceof URLSpan) || (url = ((URLSpan) obj).getURL()) == null) {
                return;
            }
            mY3jR.eszJ2B0a(new Bv3FS.AAnYcst(url, ycaGN, vVpVRy), i10, i11);
        }
    }

    public static final androidx.compose.ui.text.font.VI3TfJlk ivfTYNl(String str) {
        if (str != null && str.length() != 0) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typeface = Typeface.DEFAULT;
            if (Intrinsics.areEqual(typefaceCreate, typeface) || Intrinsics.areEqual(typefaceCreate, Typeface.create(typeface, 0))) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null) {
                return androidx.compose.ui.text.font.W7Cnq5.eszJ2B0a(typefaceCreate);
            }
        }
        return null;
    }

    public static final EY5bX oZ7qYn(StyleSpan styleSpan) {
        int style = styleSpan.getStyle();
        if (style == 1) {
            return new EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
        }
        if (style == 2) {
            return new EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, androidx.compose.ui.text.font.IMpOqqn.eLbhX59K(androidx.compose.ui.text.font.IMpOqqn.aXYSYCVY.eszJ2B0a()), (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65527, (DefaultConstructorMarker) null);
        }
        if (style != 3) {
            return null;
        }
        return new EY5bX(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), androidx.compose.ui.text.font.IMpOqqn.eLbhX59K(androidx.compose.ui.text.font.IMpOqqn.aXYSYCVY.eszJ2B0a()), (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65523, (DefaultConstructorMarker) null);
    }

    public static final LNd998w osx7Pl0E(Spanned spanned, YcaGN ycaGN, VVpVRy vVpVRy) {
        LNd998w.MY3jR mY3jRAppend = new LNd998w.MY3jR(spanned.length()).append(spanned);
        aXYSYCVY(mY3jRAppend, spanned, ycaGN, vVpVRy);
        return mY3jRAppend.rJCQt16();
    }

    public static final EY5bX rjljd6i(TypefaceSpan typefaceSpan) {
        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkIvfTYNl;
        String family = typefaceSpan.getFamily();
        androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
        if (Intrinsics.areEqual(family, mY3jR.eszJ2B0a().yxejkub())) {
            vI3TfJlkIvfTYNl = mY3jR.eszJ2B0a();
        } else if (Intrinsics.areEqual(family, mY3jR.eLbhX59K().yxejkub())) {
            vI3TfJlkIvfTYNl = mY3jR.eLbhX59K();
        } else if (Intrinsics.areEqual(family, mY3jR.zDWsfFRp().yxejkub())) {
            vI3TfJlkIvfTYNl = mY3jR.zDWsfFRp();
        } else {
            vI3TfJlkIvfTYNl = Intrinsics.areEqual(family, mY3jR.ivfTYNl().yxejkub()) ? mY3jR.ivfTYNl() : ivfTYNl(typefaceSpan.getFamily());
        }
        return new EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkIvfTYNl, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65503, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LNd998w zDWsfFRp(LNd998w.AAnYcst aAnYcst, String str, YcaGN ycaGN, VVpVRy vVpVRy, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ycaGN = null;
        }
        if ((i10 & 4) != 0) {
            vVpVRy = null;
        }
        return eLbhX59K(aAnYcst, str, ycaGN, vVpVRy);
    }
}
