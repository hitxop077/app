package androidx.compose.ui.semantics;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import xl5xlb0t.H8UuVVi;
import xl5xlb0t.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a {
    public static final Gyx10a eszJ2B0a = new Gyx10a();
    public static final Jg4Z0Io9 aXYSYCVY = AXWzg4r.aXYSYCVY("ContentDescription", AAnYcst.INSTANCE);
    public static final Jg4Z0Io9 eLbhX59K = AXWzg4r.eszJ2B0a("StateDescription");
    public static final Jg4Z0Io9 zDWsfFRp = AXWzg4r.eszJ2B0a("ProgressBarRangeInfo");
    public static final Jg4Z0Io9 ivfTYNl = AXWzg4r.aXYSYCVY("PaneTitle", W7Cnq5.INSTANCE);
    public static final Jg4Z0Io9 osx7Pl0E = AXWzg4r.eszJ2B0a("SelectableGroup");
    public static final Jg4Z0Io9 dUI84 = AXWzg4r.eszJ2B0a("CollectionInfo");
    public static final Jg4Z0Io9 oZ7qYn = AXWzg4r.eszJ2B0a("CollectionItemInfo");
    public static final Jg4Z0Io9 rjljd6i = AXWzg4r.eszJ2B0a(SFConstants.SF_HEADING_CONTENT_DESCRIPTION);
    public static final Jg4Z0Io9 zPJpxWz = AXWzg4r.eszJ2B0a(SDKConstants.PG_GA_EVENT_DISABLED);
    public static final Jg4Z0Io9 qLLw0g = AXWzg4r.eszJ2B0a("LiveRegion");
    public static final Jg4Z0Io9 q1ORKN = AXWzg4r.eszJ2B0a("Focused");
    public static final Jg4Z0Io9 uTIfLNK0 = AXWzg4r.eszJ2B0a("IsTraversalGroup");
    public static final Jg4Z0Io9 uYRSwDm = new Jg4Z0Io9("InvisibleToUser", LNd998w.INSTANCE);
    public static final Jg4Z0Io9 yxejkub = new Jg4Z0Io9("ContentType", RFQ3AA8.INSTANCE);
    public static final Jg4Z0Io9 mTWLV = new Jg4Z0Io9("ContentDataType", MY3jR.INSTANCE);
    public static final Jg4Z0Io9 rJCQt16 = AXWzg4r.aXYSYCVY("TraversalIndex", Lx1jI.INSTANCE);
    public static final Jg4Z0Io9 jAM6dcNA = AXWzg4r.eszJ2B0a("HorizontalScrollAxisRange");
    public static final Jg4Z0Io9 rtsRj = AXWzg4r.eszJ2B0a("VerticalScrollAxisRange");
    public static final Jg4Z0Io9 oyaOvpOs = AXWzg4r.aXYSYCVY("IsPopup", XbU7b.INSTANCE);
    public static final Jg4Z0Io9 n84TFkA9 = AXWzg4r.aXYSYCVY("IsDialog", N1vNRFSd.INSTANCE);
    public static final Jg4Z0Io9 bsO5Vo = AXWzg4r.aXYSYCVY("Role", GU39Hcg.INSTANCE);
    public static final Jg4Z0Io9 sMxPLer = new Jg4Z0Io9(tqdchUKWAvwgVj.NvPrYTpeoH, false, HicDZW.INSTANCE);
    public static final Jg4Z0Io9 c1pvtY = AXWzg4r.aXYSYCVY("Text", JQAVH.INSTANCE);
    public static final Jg4Z0Io9 eImdmIyv = new Jg4Z0Io9("TextSubstitution", null, 2, null);
    public static final Jg4Z0Io9 mK94T = new Jg4Z0Io9("IsShowingTextSubstitution", null, 2, null);
    public static final Jg4Z0Io9 eTQUrp = AXWzg4r.eszJ2B0a("EditableText");
    public static final Jg4Z0Io9 nyeBEo = AXWzg4r.eszJ2B0a("TextSelectionRange");
    public static final Jg4Z0Io9 wtGiK9b = AXWzg4r.eszJ2B0a("ImeAction");
    public static final Jg4Z0Io9 jdF33N = AXWzg4r.eszJ2B0a("Selected");
    public static final Jg4Z0Io9 gA0EO = AXWzg4r.eszJ2B0a("ToggleableState");
    public static final Jg4Z0Io9 fk0tr = AXWzg4r.eszJ2B0a("Password");
    public static final Jg4Z0Io9 z3luKc = AXWzg4r.eszJ2B0a("Error");
    public static final Jg4Z0Io9 egsKh = new Jg4Z0Io9("IndexForKey", null, 2, null);
    public static final Jg4Z0Io9 ceTXybVl = new Jg4Z0Io9("IsEditable", null, 2, null);
    public static final Jg4Z0Io9 d3penA = new Jg4Z0Io9("MaxTextLength", null, 2, null);
    public static final int f4bPf = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final List<String> invoke(List<String> list, List<String> list2) {
            List<String> mutableList;
            if (list == null || (mutableList = CollectionsKt.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function2 {
        public static final JQAVH INSTANCE = new JQAVH();

        public JQAVH() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final List<androidx.compose.ui.text.LNd998w> invoke(List<androidx.compose.ui.text.LNd998w> list, List<androidx.compose.ui.text.LNd998w> list2) {
            List<androidx.compose.ui.text.LNd998w> mutableList;
            if (list == null || (mutableList = CollectionsKt.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function2 {
        public static final Lx1jI INSTANCE = new Lx1jI();

        public Lx1jI() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((Float) obj, ((Number) obj2).floatValue());
        }

        public final Float invoke(Float f10, float f11) {
            return f10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            android.support.v4.media.MY3jR.eszJ2B0a(obj2);
            invoke((LksRT6) null, (LksRT6) null);
            return null;
        }

        public final LksRT6 invoke(LksRT6 lksRT6, LksRT6 lksRT7) {
            return lksRT6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function2 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final String invoke(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }

    public final Jg4Z0Io9 aXYSYCVY() {
        return oZ7qYn;
    }

    public final Jg4Z0Io9 bsO5Vo() {
        return ivfTYNl;
    }

    public final Jg4Z0Io9 c1pvtY() {
        return zDWsfFRp;
    }

    public final Jg4Z0Io9 ceTXybVl() {
        return rtsRj;
    }

    public final Jg4Z0Io9 dUI84() {
        return eTQUrp;
    }

    public final Jg4Z0Io9 eImdmIyv() {
        return bsO5Vo;
    }

    public final Jg4Z0Io9 eLbhX59K() {
        return mTWLV;
    }

    public final Jg4Z0Io9 eTQUrp() {
        return jdF33N;
    }

    public final Jg4Z0Io9 egsKh() {
        return rJCQt16;
    }

    public final Jg4Z0Io9 eszJ2B0a() {
        return dUI84;
    }

    public final Jg4Z0Io9 fk0tr() {
        return eImdmIyv;
    }

    public final Jg4Z0Io9 gA0EO() {
        return nyeBEo;
    }

    public final Jg4Z0Io9 ivfTYNl() {
        return yxejkub;
    }

    public final Jg4Z0Io9 jAM6dcNA() {
        return mK94T;
    }

    public final Jg4Z0Io9 jdF33N() {
        return c1pvtY;
    }

    public final Jg4Z0Io9 mK94T() {
        return osx7Pl0E;
    }

    public final Jg4Z0Io9 mTWLV() {
        return ceTXybVl;
    }

    public final Jg4Z0Io9 n84TFkA9() {
        return d3penA;
    }

    public final Jg4Z0Io9 nyeBEo() {
        return eLbhX59K;
    }

    public final Jg4Z0Io9 oZ7qYn() {
        return z3luKc;
    }

    public final Jg4Z0Io9 osx7Pl0E() {
        return zPJpxWz;
    }

    public final Jg4Z0Io9 oyaOvpOs() {
        return qLLw0g;
    }

    public final Jg4Z0Io9 q1ORKN() {
        return wtGiK9b;
    }

    public final Jg4Z0Io9 qLLw0g() {
        return jAM6dcNA;
    }

    public final Jg4Z0Io9 rJCQt16() {
        return oyaOvpOs;
    }

    public final Jg4Z0Io9 rjljd6i() {
        return q1ORKN;
    }

    public final Jg4Z0Io9 rtsRj() {
        return uTIfLNK0;
    }

    public final Jg4Z0Io9 sMxPLer() {
        return fk0tr;
    }

    public final Jg4Z0Io9 uTIfLNK0() {
        return egsKh;
    }

    public final Jg4Z0Io9 uYRSwDm() {
        return uYRSwDm;
    }

    public final Jg4Z0Io9 wtGiK9b() {
        return sMxPLer;
    }

    public final Jg4Z0Io9 yxejkub() {
        return n84TFkA9;
    }

    public final Jg4Z0Io9 z3luKc() {
        return gA0EO;
    }

    public final Jg4Z0Io9 zDWsfFRp() {
        return aXYSYCVY;
    }

    public final Jg4Z0Io9 zPJpxWz() {
        return rjljd6i;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function2 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m242invokeqtAw6s((androidx.compose.ui.semantics.W7Cnq5) obj, ((androidx.compose.ui.semantics.W7Cnq5) obj2).uYRSwDm());
        }

        /* JADX INFO: renamed from: invoke-qtA-w6s, reason: not valid java name */
        public final androidx.compose.ui.semantics.W7Cnq5 m242invokeqtAw6s(androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, int i10) {
            return w7Cnq5;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function2 {
        public static final HicDZW INSTANCE = new HicDZW();

        public HicDZW() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final String invoke(String str, String str2) {
            return str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            android.support.v4.media.MY3jR.eszJ2B0a(obj2);
            throw null;
        }

        /* JADX INFO: renamed from: invoke-x33U9Dw, reason: not valid java name */
        public final H8UuVVi m243invokex33U9Dw(H8UuVVi h8UuVVi, int i10) {
            return h8UuVVi;
        }
    }
}
