package u7rjw8k1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Q5YIo extends B7egvu implements Iterable, KMappedMarker {
    public static final MY3jR dNE3s = new MY3jR(null);
    public final androidx.navigation.internal.RkdvoZ pz7TsV;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final B7egvu eLbhX59K(B7egvu it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof Q5YIo)) {
                return null;
            }
            Q5YIo q5YIo = (Q5YIo) it2;
            return q5YIo.kOOHmYh(q5YIo.baBvqf());
        }

        public final Sequence aXYSYCVY(Q5YIo q5YIo) {
            Intrinsics.checkNotNullParameter(q5YIo, "<this>");
            return SequencesKt.generateSequence(q5YIo, (Function1<? super Q5YIo, ? extends Q5YIo>) new Function1() { // from class: u7rjw8k1.TPlO3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Q5YIo.MY3jR.eLbhX59K((B7egvu) obj);
                }
            });
        }

        public final B7egvu zDWsfFRp(Q5YIo q5YIo) {
            Intrinsics.checkNotNullParameter(q5YIo, "<this>");
            return (B7egvu) SequencesKt.last(aXYSYCVY(q5YIo));
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q5YIo(HUwff navGraphNavigator) {
        super(navGraphNavigator);
        Intrinsics.checkNotNullParameter(navGraphNavigator, "navGraphNavigator");
        this.pz7TsV = new androidx.navigation.internal.RkdvoZ(this);
    }

    public final B7egvu akPTh9t(String route, boolean z10) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.pz7TsV.zDWsfFRp(route, z10);
    }

    public final int baBvqf() {
        return this.pz7TsV.q1ORKN();
    }

    public final void bzHsCEa(B7egvu node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.pz7TsV.eszJ2B0a(node);
    }

    @Override // u7rjw8k1.B7egvu
    public String c1pvtY() {
        return this.pz7TsV.dUI84(super.c1pvtY());
    }

    @Override // u7rjw8k1.B7egvu
    public B7egvu.AAnYcst d3penA(ZnYtB8l navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return this.pz7TsV.yxejkub(super.d3penA(navDeepLinkRequest), navDeepLinkRequest);
    }

    public final androidx.collection.AL02fFI dhljW() {
        return this.pz7TsV.oZ7qYn();
    }

    @Override // u7rjw8k1.B7egvu
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Q5YIo) && super.equals(obj)) {
            Q5YIo q5YIo = (Q5YIo) obj;
            if (dhljW().jAM6dcNA() == q5YIo.dhljW().jAM6dcNA() && baBvqf() == q5YIo.baBvqf()) {
                for (B7egvu b7egvu : SequencesKt.asSequence(androidx.collection.ZnYtB8l.aXYSYCVY(dhljW()))) {
                    if (!Intrinsics.areEqual(b7egvu, q5YIo.dhljW().ivfTYNl(b7egvu.eImdmIyv()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void gbFHS2(int i10) {
        this.pz7TsV.jAM6dcNA(i10);
    }

    @Override // u7rjw8k1.B7egvu
    public int hashCode() {
        int iBaBvqf = baBvqf();
        androidx.collection.AL02fFI aL02fFIDhljW = dhljW();
        int iJAM6dcNA = aL02fFIDhljW.jAM6dcNA();
        for (int i10 = 0; i10 < iJAM6dcNA; i10++) {
            iBaBvqf = (((iBaBvqf * 31) + aL02fFIDhljW.uTIfLNK0(i10)) * 31) + ((B7egvu) aL02fFIDhljW.rtsRj(i10)).hashCode();
        }
        return iBaBvqf;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.pz7TsV.uYRSwDm();
    }

    public final B7egvu kOOHmYh(int i10) {
        return this.pz7TsV.aXYSYCVY(i10);
    }

    public final B7egvu.AAnYcst oFBLnx7(ZnYtB8l navDeepLinkRequest, boolean z10, boolean z11, B7egvu lastVisited) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        return this.pz7TsV.mTWLV(super.d3penA(navDeepLinkRequest), navDeepLinkRequest, z10, z11, lastVisited);
    }

    public final B7egvu oqgjooY(int i10, B7egvu b7egvu, boolean z10, B7egvu b7egvu2) {
        return this.pz7TsV.ivfTYNl(i10, b7egvu, z10, b7egvu2);
    }

    public final String pXVfQS() {
        return this.pz7TsV.rjljd6i();
    }

    @Override // u7rjw8k1.B7egvu
    public void sgXstV(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.sgXstV(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, mkof89x.MY3jR.NavGraphNavigator);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        gbFHS2(typedArrayObtainAttributes.getResourceId(mkof89x.MY3jR.NavGraphNavigator_startDestination, 0));
        this.pz7TsV.rJCQt16(B7egvu.fdmP9GD.zDWsfFRp(new androidx.navigation.internal.W7Cnq5(context), this.pz7TsV.zPJpxWz()));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    @Override // u7rjw8k1.B7egvu
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        B7egvu b7egvuWZvYQ = wZvYQ(zlPyDfl());
        if (b7egvuWZvYQ == null) {
            b7egvuWZvYQ = kOOHmYh(baBvqf());
        }
        sb2.append(" startDestination=");
        if (b7egvuWZvYQ != null) {
            sb2.append("{");
            sb2.append(b7egvuWZvYQ.toString());
            sb2.append("}");
        } else if (zlPyDfl() != null) {
            sb2.append(zlPyDfl());
        } else if (this.pz7TsV.qLLw0g() != null) {
            sb2.append(this.pz7TsV.qLLw0g());
        } else {
            sb2.append("0x" + Integer.toHexString(this.pz7TsV.zPJpxWz()));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final B7egvu wZvYQ(String str) {
        return this.pz7TsV.eLbhX59K(str);
    }

    public final String zlPyDfl() {
        return this.pz7TsV.uTIfLNK0();
    }
}
