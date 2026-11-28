package p297jl;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.drawscope.W7Cnq5;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.LNd998w;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.Lx1jI;
import androidx.compose.ui.text.style.U080F;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import p205gl.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Regex aXYSYCVY = new Regex("[^\\s]+@[^\\s]+");
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: jl.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.rjljd6i();
        }
    });
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;

        public AAnYcst(String maskedText, int i10, int i11) {
            Intrinsics.checkNotNullParameter(maskedText, "maskedText");
            this.eszJ2B0a = maskedText;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final int eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eLbhX59K == aAnYcst.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "SplicedMask(maskedText=" + this.eszJ2B0a + ", startIndex=" + this.aXYSYCVY + ", endIndex=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = value;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "ExtractedToken(startIndex=" + this.eszJ2B0a + ", value=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.values().length];
            try {
                iArr[W7Cnq5.PRIMARY_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W7Cnq5.SHARE_RECEIPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Vf.MY3jR dUI84(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Vf.AAnYcst.eszJ2B0a.ivfTYNl(it2);
    }

    public static final Vf.MY3jR mTWLV(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Vf.AAnYcst.eszJ2B0a.ivfTYNl(it2);
    }

    public static /* synthetic */ CharSequence osx7Pl0E(N1vNRFSd n1vNRFSd, String str, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function1 = new Function1() { // from class: jl.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return N1vNRFSd.dUI84((String) obj2);
                }
            };
        }
        return n1vNRFSd.ivfTYNl(str, i10, function1);
    }

    public static final Unit rjljd6i() {
        Vf.RFQ3AA8.eszJ2B0a(new Function0() { // from class: jl.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(N1vNRFSd.zPJpxWz());
            }
        });
        return Unit.INSTANCE;
    }

    public static final boolean zPJpxWz() {
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        return mY3jR.oZuW0() || mY3jR.rD35B();
    }

    public final CharSequence ivfTYNl(String raw, int i10, Function1 mask) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(mask, "mask");
        AAnYcst aAnYcstUYRSwDm = uYRSwDm(raw, mask);
        if (aAnYcstUYRSwDm == null) {
            return raw;
        }
        SpannableString spannableString = new SpannableString(aAnYcstUYRSwDm.aXYSYCVY());
        int iCoerceIn = RangesKt.coerceIn(aAnYcstUYRSwDm.eLbhX59K(), 0, spannableString.length());
        int iCoerceIn2 = RangesKt.coerceIn(aAnYcstUYRSwDm.eszJ2B0a(), iCoerceIn, spannableString.length());
        if (iCoerceIn2 > iCoerceIn) {
            spannableString.setSpan(new ForegroundColorSpan(i10), iCoerceIn, iCoerceIn2, 33);
        }
        return spannableString;
    }

    public final void oZ7qYn(TextView textView, String str, W7Cnq5 surface) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CharSequence charSequenceRJCQt16 = rJCQt16(context, str, surface);
        textView.setText(charSequenceRJCQt16);
        String string = charSequenceRJCQt16.toString();
        if (string.length() <= 0) {
            string = null;
        }
        textView.setContentDescription(string);
    }

    public final Unit q1ORKN() {
        eLbhX59K.getValue();
        return Unit.INSTANCE;
    }

    public final MY3jR qLLw0g(String raw) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(raw, "raw");
        MatchResult matchResult = (MatchResult) SequencesKt.lastOrNull(Regex.findAll$default(aXYSYCVY, raw, 0, 2, null));
        if (matchResult == null) {
            return null;
        }
        String value = matchResult.getValue();
        int length = value.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                char cCharAt = value.charAt(length);
                if (cCharAt != ',' && cCharAt != '.' && cCharAt != ';' && cCharAt != ':') {
                    charSequenceSubSequence = value.subSequence(0, length + 1);
                } else {
                    if (i10 < 0) {
                        break;
                    }
                    length = i10;
                }
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return new MY3jR(matchResult.getRange().getFirst(), charSequenceSubSequence.toString());
    }

    public final CharSequence rJCQt16(Context context, String str, W7Cnq5 surface) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (str == null || str.length() == 0) {
            return str == null ? "" : str;
        }
        if (!uTIfLNK0(surface)) {
            return str;
        }
        q1ORKN();
        return osx7Pl0E(this, str, O5Z56VT6.eszJ2B0a.bzHsCEa(context), null, 4, null);
    }

    public final boolean uTIfLNK0(W7Cnq5 w7Cnq5) {
        int i10 = RFQ3AA8.eszJ2B0a[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return Wk.MY3jR.eszJ2B0a.oZuW0();
        }
        if (i10 == 2) {
            return Wk.MY3jR.eszJ2B0a.rD35B();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final AAnYcst uYRSwDm(String raw, Function1 mask) {
        Vf.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(mask, "mask");
        MY3jR mY3jRQLLw0g = qLLw0g(raw);
        if (mY3jRQLLw0g == null || (mY3jR = (Vf.MY3jR) mask.invoke(mY3jRQLLw0g.aXYSYCVY())) == null) {
            return null;
        }
        int iEszJ2B0a = mY3jRQLLw0g.eszJ2B0a();
        String strSubstring = raw.substring(mY3jRQLLw0g.eszJ2B0a() + mY3jRQLLw0g.aXYSYCVY().length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = raw.substring(0, iEszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new AAnYcst(strSubstring2 + mY3jR.aXYSYCVY() + strSubstring, mY3jR.eLbhX59K() + iEszJ2B0a, mY3jR.eszJ2B0a() + iEszJ2B0a);
    }

    public final LNd998w yxejkub(String raw, long j10, W7Cnq5 surface) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (raw.length() == 0 || !uTIfLNK0(surface)) {
            return new LNd998w(raw, null, null, 6, null);
        }
        q1ORKN();
        AAnYcst aAnYcstUYRSwDm = uYRSwDm(raw, new Function1() { // from class: jl.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.mTWLV((String) obj);
            }
        });
        if (aAnYcstUYRSwDm == null) {
            return new LNd998w(raw, null, null, 6, null);
        }
        int iCoerceIn = RangesKt.coerceIn(aAnYcstUYRSwDm.eLbhX59K(), 0, aAnYcstUYRSwDm.aXYSYCVY().length());
        int iCoerceIn2 = RangesKt.coerceIn(aAnYcstUYRSwDm.eszJ2B0a(), iCoerceIn, aAnYcstUYRSwDm.aXYSYCVY().length());
        LNd998w.MY3jR mY3jR = new LNd998w.MY3jR(0, 1, null);
        mY3jR.zPJpxWz(aAnYcstUYRSwDm.aXYSYCVY());
        if (iCoerceIn2 > iCoerceIn) {
            mY3jR.zDWsfFRp(new EY5bX(j10, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (U080F) null, (yerx2.N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65534, (DefaultConstructorMarker) null), iCoerceIn, iCoerceIn2);
        }
        return mY3jR.rJCQt16();
    }
}
