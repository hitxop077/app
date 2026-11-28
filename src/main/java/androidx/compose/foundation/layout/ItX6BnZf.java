package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ItX6BnZf {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final Function1 ivfTYNl;
    public final Function1 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.ExpandIndicator.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.ExpandOrCollapseIndicator.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        Visible,
        Clip,
        ExpandIndicator,
        ExpandOrCollapseIndicator
    }

    public /* synthetic */ ItX6BnZf(MY3jR mY3jR, int i10, int i11, Function1 function1, Function1 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, i10, i11, function1, function2);
    }

    public final GMtmhHQ aXYSYCVY() {
        return new GMtmhHQ(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
    }

    public final void eszJ2B0a(GMtmhHQ gMtmhHQ, List list) {
        Function1 function1 = this.zDWsfFRp;
        Function2 function2 = function1 != null ? (Function2) function1.invoke(gMtmhHQ) : null;
        Function1 function3 = this.ivfTYNl;
        Function2 function4 = function3 != null ? (Function2) function3.invoke(gMtmhHQ) : null;
        int i10 = AAnYcst.eszJ2B0a[this.eszJ2B0a.ordinal()];
        if (i10 == 1) {
            if (function2 != null) {
                list.add(function2);
            }
        } else {
            if (i10 != 2) {
                return;
            }
            if (function2 != null) {
                list.add(function2);
            }
            if (function4 != null) {
                list.add(function4);
            }
        }
    }

    public ItX6BnZf(MY3jR mY3jR, int i10, int i11, Function1 function1, Function1 function2) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = function1;
        this.ivfTYNl = function2;
    }
}
