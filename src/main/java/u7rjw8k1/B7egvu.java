package u7rjw8k1;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class B7egvu {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public static final Map vskcqLTQ = new LinkedHashMap();
    public Q5YIo gmzPK;
    public final String njNibPNp;
    public final androidx.navigation.internal.LksRT6 vo5p9AUA;
    public final androidx.collection.AL02fFI xINpNt2d;
    public CharSequence zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparable {
        public final int fdmP9GD;
        public final boolean gmzPK;
        public final B7egvu njNibPNp;
        public final Bundle vo5p9AUA;
        public final boolean xINpNt2d;
        public final int zYD7SXW6;

        public AAnYcst(B7egvu destination, Bundle bundle, boolean z10, int i10, boolean z11, int i11) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.njNibPNp = destination;
            this.vo5p9AUA = bundle;
            this.gmzPK = z10;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = z11;
            this.fdmP9GD = i11;
        }

        public final Bundle dUI84() {
            return this.vo5p9AUA;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(AAnYcst other) {
            Intrinsics.checkNotNullParameter(other, "other");
            boolean z10 = this.gmzPK;
            if (z10 && !other.gmzPK) {
                return 1;
            }
            if (!z10 && other.gmzPK) {
                return -1;
            }
            int i10 = this.zYD7SXW6 - other.zYD7SXW6;
            if (i10 > 0) {
                return 1;
            }
            if (i10 < 0) {
                return -1;
            }
            Bundle bundle = this.vo5p9AUA;
            if (bundle != null && other.vo5p9AUA == null) {
                return 1;
            }
            if (bundle == null && other.vo5p9AUA != null) {
                return -1;
            }
            if (bundle != null) {
                int iC1pvtY = sw8h7mi.RFQ3AA8.c1pvtY(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle));
                Bundle bundle2 = other.vo5p9AUA;
                Intrinsics.checkNotNull(bundle2);
                int iC1pvtY2 = iC1pvtY - sw8h7mi.RFQ3AA8.c1pvtY(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle2));
                if (iC1pvtY2 > 0) {
                    return 1;
                }
                if (iC1pvtY2 < 0) {
                    return -1;
                }
            }
            boolean z11 = this.xINpNt2d;
            if (z11 && !other.xINpNt2d) {
                return 1;
            }
            if (z11 || !other.xINpNt2d) {
                return this.fdmP9GD - other.fdmP9GD;
            }
            return -1;
        }

        public final boolean oZ7qYn(Bundle bundle) {
            Bundle bundle2;
            if (bundle == null || (bundle2 = this.vo5p9AUA) == null) {
                return false;
            }
            Set<String> setKeySet = bundle2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
                Intrinsics.checkNotNull(str);
                if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, str)) {
                    return false;
                }
                Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) this.njNibPNp.mTWLV().get(str);
                ROakya rOakyaEszJ2B0a = jg4Z0Io9 != null ? jg4Z0Io9.eszJ2B0a() : null;
                Object objEszJ2B0a = rOakyaEszJ2B0a != null ? rOakyaEszJ2B0a.eszJ2B0a(this.vo5p9AUA, str) : null;
                Object objEszJ2B0a2 = rOakyaEszJ2B0a != null ? rOakyaEszJ2B0a.eszJ2B0a(bundle, str) : null;
                if (rOakyaEszJ2B0a != null && !rOakyaEszJ2B0a.zPJpxWz(objEszJ2B0a, objEszJ2B0a2)) {
                    return false;
                }
            }
            return true;
        }

        public final B7egvu osx7Pl0E() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final B7egvu aXYSYCVY(B7egvu it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.fk0tr();
        }

        public final String eLbhX59K(String str) {
            if (str == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + str;
        }

        public final Sequence ivfTYNl(B7egvu b7egvu) {
            Intrinsics.checkNotNullParameter(b7egvu, "<this>");
            return SequencesKt.generateSequence(b7egvu, (Function1<? super B7egvu, ? extends B7egvu>) new Function1() { // from class: u7rjw8k1.DrXCNOo9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return B7egvu.MY3jR.aXYSYCVY((B7egvu) obj);
                }
            });
        }

        public final String zDWsfFRp(androidx.navigation.internal.W7Cnq5 context, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            return i10 <= 16777215 ? String.valueOf(i10) : context.eLbhX59K(i10);
        }

        public MY3jR() {
        }
    }

    public B7egvu(String navigatorName) {
        Intrinsics.checkNotNullParameter(navigatorName, "navigatorName");
        this.njNibPNp = navigatorName;
        this.vo5p9AUA = new androidx.navigation.internal.LksRT6(this);
        this.xINpNt2d = new androidx.collection.AL02fFI(0, 1, null);
    }

    public static /* synthetic */ int[] q1ORKN(B7egvu b7egvu, B7egvu b7egvu2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i10 & 1) != 0) {
            b7egvu2 = null;
        }
        return b7egvu.qLLw0g(b7egvu2);
    }

    public final void aNB31q(int i10) {
        this.vo5p9AUA.n84TFkA9(i10);
    }

    public String c1pvtY() {
        String strNyeBEo = nyeBEo();
        return strNyeBEo == null ? String.valueOf(eImdmIyv()) : strNyeBEo;
    }

    public final boolean ceTXybVl(String route, Bundle bundle) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.vo5p9AUA.jAM6dcNA(route, bundle);
    }

    public AAnYcst d3penA(ZnYtB8l navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return this.vo5p9AUA.rtsRj(navDeepLinkRequest);
    }

    public final Bundle dUI84(Bundle bundle) {
        return this.vo5p9AUA.zPJpxWz(bundle);
    }

    public final int eImdmIyv() {
        return this.vo5p9AUA.uTIfLNK0();
    }

    public final void eLbhX59K(String argumentName, Jg4Z0Io9 argument) {
        Intrinsics.checkNotNullParameter(argumentName, "argumentName");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.vo5p9AUA.dUI84(argumentName, argument);
    }

    public final String egsKh() {
        return this.vo5p9AUA.yxejkub();
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof B7egvu)) {
            B7egvu b7egvu = (B7egvu) obj;
            boolean zAreEqual = Intrinsics.areEqual(sMxPLer(), b7egvu.sMxPLer());
            if (this.xINpNt2d.jAM6dcNA() != b7egvu.xINpNt2d.jAM6dcNA()) {
                z10 = false;
                break;
            }
            Iterator it2 = SequencesKt.asSequence(androidx.collection.ZnYtB8l.eszJ2B0a(this.xINpNt2d)).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                int iIntValue = ((Number) it2.next()).intValue();
                if (!Intrinsics.areEqual(this.xINpNt2d.ivfTYNl(iIntValue), b7egvu.xINpNt2d.ivfTYNl(iIntValue))) {
                    z10 = false;
                    break;
                }
            }
            if (mTWLV().size() != b7egvu.mTWLV().size()) {
                z11 = false;
                break;
            }
            Iterator it3 = MapsKt.asSequence(mTWLV()).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z11 = true;
                    break;
                }
                Map.Entry entry = (Map.Entry) it3.next();
                if (!b7egvu.mTWLV().containsKey(entry.getKey()) || !Intrinsics.areEqual(b7egvu.mTWLV().get(entry.getKey()), entry.getValue())) {
                    z11 = false;
                    break;
                }
            }
            if (eImdmIyv() == b7egvu.eImdmIyv() && Intrinsics.areEqual(egsKh(), b7egvu.egsKh()) && zAreEqual && z10 && z11) {
                return true;
            }
        }
        return false;
    }

    public final void fIz14cTt(String str) {
        this.vo5p9AUA.bsO5Vo(str);
    }

    public final Q5YIo fk0tr() {
        return this.gmzPK;
    }

    public final void hOK23P5(String str) {
        this.vo5p9AUA.sMxPLer(str);
    }

    public int hashCode() {
        int iEImdmIyv = eImdmIyv() * 31;
        String strEgsKh = egsKh();
        int iHashCode = iEImdmIyv + (strEgsKh != null ? strEgsKh.hashCode() : 0);
        for (ZTkvew3 zTkvew3 : sMxPLer()) {
            int i10 = iHashCode * 31;
            String strZ3luKc = zTkvew3.z3luKc();
            int iHashCode2 = (i10 + (strZ3luKc != null ? strZ3luKc.hashCode() : 0)) * 31;
            String strMTWLV = zTkvew3.mTWLV();
            int iHashCode3 = (iHashCode2 + (strMTWLV != null ? strMTWLV.hashCode() : 0)) * 31;
            String strNyeBEo = zTkvew3.nyeBEo();
            iHashCode = iHashCode3 + (strNyeBEo != null ? strNyeBEo.hashCode() : 0);
        }
        Iterator itAXYSYCVY = androidx.collection.ZnYtB8l.aXYSYCVY(this.xINpNt2d);
        while (itAXYSYCVY.hasNext()) {
            NUIvmoc nUIvmoc = (NUIvmoc) itAXYSYCVY.next();
            int iAXYSYCVY = ((iHashCode * 31) + nUIvmoc.aXYSYCVY()) * 31;
            FtRxP0tp ftRxP0tpELbhX59K = nUIvmoc.eLbhX59K();
            iHashCode = iAXYSYCVY + (ftRxP0tpELbhX59K != null ? ftRxP0tpELbhX59K.hashCode() : 0);
            Bundle bundleEszJ2B0a = nUIvmoc.eszJ2B0a();
            if (bundleEszJ2B0a != null) {
                iHashCode = (iHashCode * 31) + sw8h7mi.RFQ3AA8.zDWsfFRp(sw8h7mi.RFQ3AA8.eszJ2B0a(bundleEszJ2B0a));
            }
        }
        for (String str : mTWLV().keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str.hashCode()) * 31;
            Object obj = mTWLV().get(str);
            iHashCode = iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void ivfTYNl(ZTkvew3 navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        this.vo5p9AUA.rjljd6i(navDeepLink);
    }

    public final Map mTWLV() {
        return MapsKt.toMap(this.vo5p9AUA.qLLw0g());
    }

    public final AAnYcst myMyVU(String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.vo5p9AUA.oyaOvpOs(route);
    }

    public final String nyeBEo() {
        return this.vo5p9AUA.uYRSwDm();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    public final int[] qLLw0g(B7egvu b7egvu) {
        ArrayDeque arrayDeque = new ArrayDeque();
        B7egvu b7egvu2 = this;
        while (true) {
            Intrinsics.checkNotNull(b7egvu2);
            Q5YIo q5YIo = b7egvu2.gmzPK;
            if ((b7egvu != null ? b7egvu.gmzPK : null) != null) {
                Q5YIo q5YIo2 = b7egvu.gmzPK;
                Intrinsics.checkNotNull(q5YIo2);
                if (q5YIo2.kOOHmYh(b7egvu2.eImdmIyv()) != b7egvu2) {
                    if (q5YIo != null || q5YIo.baBvqf() != b7egvu2.eImdmIyv()) {
                        arrayDeque.addFirst(b7egvu2);
                    }
                    if (!Intrinsics.areEqual(q5YIo, b7egvu) || q5YIo == null) {
                        break;
                    }
                    b7egvu2 = q5YIo;
                } else {
                    arrayDeque.addFirst(b7egvu2);
                    break;
                }
            } else {
                if (q5YIo != null) {
                    arrayDeque.addFirst(b7egvu2);
                } else {
                    arrayDeque.addFirst(b7egvu2);
                }
                if (!Intrinsics.areEqual(q5YIo, b7egvu)) {
                    break;
                }
                b7egvu2 = q5YIo;
            }
        }
        List list = CollectionsKt.toList(arrayDeque);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((B7egvu) it2.next()).eImdmIyv()));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public final List sMxPLer() {
        return this.vo5p9AUA.q1ORKN();
    }

    public final void sVizei(Q5YIo q5YIo) {
        this.gmzPK = q5YIo;
    }

    public void sgXstV(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, mkof89x.MY3jR.Navigator);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
        hOK23P5(typedArrayObtainAttributes.getString(mkof89x.MY3jR.Navigator_route));
        int i10 = mkof89x.MY3jR.Navigator_android_id;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            aNB31q(typedArrayObtainAttributes.getResourceId(i10, 0));
            fIz14cTt(fdmP9GD.zDWsfFRp(new androidx.navigation.internal.W7Cnq5(context), eImdmIyv()));
        }
        this.zYD7SXW6 = typedArrayObtainAttributes.getText(mkof89x.MY3jR.Navigator_android_label);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        if (nyeBEo() == null) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(eImdmIyv()));
        } else {
            sb2.append(nyeBEo());
        }
        sb2.append(")");
        String strEgsKh = egsKh();
        if (strEgsKh != null && !StringsKt.isBlank(strEgsKh)) {
            sb2.append(" route=");
            sb2.append(egsKh());
        }
        if (this.zYD7SXW6 != null) {
            sb2.append(" label=");
            sb2.append(this.zYD7SXW6);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String wtGiK9b() {
        return this.njNibPNp;
    }

    public final void ydGaB1bU(int i10, NUIvmoc action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (yiLiUsMh()) {
            if (i10 == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.xINpNt2d.uYRSwDm(i10, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + i10 + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    public boolean yiLiUsMh() {
        return true;
    }

    public final NUIvmoc yxejkub(int i10) {
        NUIvmoc nUIvmoc = this.xINpNt2d.osx7Pl0E() ? null : (NUIvmoc) this.xINpNt2d.ivfTYNl(i10);
        if (nUIvmoc != null) {
            return nUIvmoc;
        }
        Q5YIo q5YIo = this.gmzPK;
        if (q5YIo != null) {
            return q5YIo.yxejkub(i10);
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public B7egvu(HUwff navigator) {
        this(LzHtV.aXYSYCVY.eszJ2B0a(navigator.getClass()));
        Intrinsics.checkNotNullParameter(navigator, "navigator");
    }
}
