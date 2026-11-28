package ot87kr17;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.AjKBk;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.QKCGraM;
import androidx.compose.ui.graphics.ZCSXESq;
import androidx.compose.ui.graphics.vector.JQAVH;
import androidx.compose.ui.graphics.vector.LNd998w;
import androidx.compose.ui.graphics.vector.U080F;
import fxz8mb.GU39Hcg;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final int eszJ2B0a = 0;

    public static final int aXYSYCVY(int i10, int i11) {
        if (i10 == 0) {
            return DVb0tc.eszJ2B0a.eszJ2B0a();
        }
        if (i10 != 1) {
            return i10 != 2 ? i11 : DVb0tc.eszJ2B0a.eLbhX59K();
        }
        return DVb0tc.eszJ2B0a.aXYSYCVY();
    }

    public static final int dUI84(MY3jR mY3jR, Resources resources, AttributeSet attributeSet, Resources.Theme theme, LNd998w.MY3jR mY3jR2, int i10) throws XmlPullParserException {
        int eventType = mY3jR.zPJpxWz().getEventType();
        if (eventType != 2) {
            if (eventType != 3 || !Intrinsics.areEqual("group", mY3jR.zPJpxWz().getName())) {
                return i10;
            }
            int i11 = i10 + 1;
            for (int i12 = 0; i12 < i11; i12++) {
                mY3jR2.dUI84();
            }
            return 0;
        }
        String name = mY3jR.zPJpxWz().getName();
        if (name == null) {
            return i10;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1649314686) {
            if (!name.equals("clip-path")) {
                return i10;
            }
            osx7Pl0E(mY3jR, resources, theme, attributeSet, mY3jR2);
            return i10 + 1;
        }
        if (iHashCode == 3433509) {
            if (!name.equals("path")) {
                return i10;
            }
            rjljd6i(mY3jR, resources, theme, attributeSet, mY3jR2);
            return i10;
        }
        if (iHashCode != 98629247 || !name.equals("group")) {
            return i10;
        }
        oZ7qYn(mY3jR, resources, theme, attributeSet, mY3jR2);
        return i10;
    }

    public static final int eLbhX59K(int i10, int i11) {
        if (i10 == 0) {
            return ZCSXESq.eszJ2B0a.aXYSYCVY();
        }
        if (i10 != 1) {
            return i10 != 2 ? i11 : ZCSXESq.eszJ2B0a.eszJ2B0a();
        }
        return ZCSXESq.eszJ2B0a.eLbhX59K();
    }

    public static final LNd998w.MY3jR eszJ2B0a(MY3jR mY3jR, Resources resources, Resources.Theme theme, AttributeSet attributeSet) throws XmlPullParserException {
        long jOsx7Pl0E;
        int iMK94T;
        ColorStateList colorStateListIvfTYNl;
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        TypedArray typedArrayQLLw0g = mY3jR.qLLw0g(resources, theme, attributeSet, aAnYcst.fk0tr());
        boolean zZDWsfFRp = mY3jR.zDWsfFRp(typedArrayQLLw0g, "autoMirrored", aAnYcst.eszJ2B0a(), false);
        float fDUI84 = mY3jR.dUI84(typedArrayQLLw0g, "viewportWidth", aAnYcst.egsKh(), 0.0f);
        float fDUI85 = mY3jR.dUI84(typedArrayQLLw0g, "viewportHeight", aAnYcst.z3luKc(), 0.0f);
        if (fDUI84 <= 0.0f) {
            throw new XmlPullParserException(typedArrayQLLw0g.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fDUI85 <= 0.0f) {
            throw new XmlPullParserException(typedArrayQLLw0g.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float fEszJ2B0a = mY3jR.eszJ2B0a(typedArrayQLLw0g, aAnYcst.ceTXybVl(), 0.0f);
        float fEszJ2B0a2 = mY3jR.eszJ2B0a(typedArrayQLLw0g, aAnYcst.uYRSwDm(), 0.0f);
        if (typedArrayQLLw0g.hasValue(aAnYcst.jdF33N())) {
            TypedValue typedValue = new TypedValue();
            typedArrayQLLw0g.getValue(aAnYcst.jdF33N(), typedValue);
            jOsx7Pl0E = (typedValue.type == 2 || (colorStateListIvfTYNl = mY3jR.ivfTYNl(typedArrayQLLw0g, theme, "tint", aAnYcst.jdF33N())) == null) ? ANa7XE.aXYSYCVY.osx7Pl0E() : IvVqPzQ.aXYSYCVY(colorStateListIvfTYNl.getDefaultColor());
        } else {
            jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
        }
        long j10 = jOsx7Pl0E;
        int iELbhX59K = mY3jR.eLbhX59K(typedArrayQLLw0g, aAnYcst.gA0EO(), -1);
        if (iELbhX59K == -1) {
            iMK94T = CuakH3s9.eszJ2B0a.mK94T();
        } else if (iELbhX59K == 3) {
            iMK94T = CuakH3s9.eszJ2B0a.nyeBEo();
        } else if (iELbhX59K == 5) {
            iMK94T = CuakH3s9.eszJ2B0a.mK94T();
        } else if (iELbhX59K != 9) {
            switch (iELbhX59K) {
                case 14:
                    iMK94T = CuakH3s9.eszJ2B0a.rJCQt16();
                    break;
                case 15:
                    iMK94T = CuakH3s9.eszJ2B0a.bsO5Vo();
                    break;
                case 16:
                    iMK94T = CuakH3s9.eszJ2B0a.oyaOvpOs();
                    break;
                default:
                    iMK94T = CuakH3s9.eszJ2B0a.mK94T();
                    break;
            }
        } else {
            iMK94T = CuakH3s9.eszJ2B0a.eImdmIyv();
        }
        int i10 = iMK94T;
        float fQLLw0g = GU39Hcg.qLLw0g(fEszJ2B0a / resources.getDisplayMetrics().density);
        float fQLLw0g2 = GU39Hcg.qLLw0g(fEszJ2B0a2 / resources.getDisplayMetrics().density);
        typedArrayQLLw0g.recycle();
        return new LNd998w.MY3jR(null, fQLLw0g, fQLLw0g2, fDUI84, fDUI85, j10, i10, zZDWsfFRp, 1, null);
    }

    public static final BcXKTU ivfTYNl(z6zhp7pd.LNd998w lNd998w) {
        if (!lNd998w.q1ORKN()) {
            return null;
        }
        Shader shaderOsx7Pl0E = lNd998w.osx7Pl0E();
        return shaderOsx7Pl0E != null ? AjKBk.eszJ2B0a(shaderOsx7Pl0E) : new BB13E1gA(IvVqPzQ.aXYSYCVY(lNd998w.ivfTYNl()), null);
    }

    public static final void oZ7qYn(MY3jR mY3jR, Resources resources, Resources.Theme theme, AttributeSet attributeSet, LNd998w.MY3jR mY3jR2) {
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        TypedArray typedArrayQLLw0g = mY3jR.qLLw0g(resources, theme, attributeSet, aAnYcst.ivfTYNl());
        float fDUI84 = mY3jR.dUI84(typedArrayQLLw0g, "rotation", aAnYcst.rjljd6i(), 0.0f);
        float fAXYSYCVY = mY3jR.aXYSYCVY(typedArrayQLLw0g, aAnYcst.dUI84(), 0.0f);
        float fAXYSYCVY2 = mY3jR.aXYSYCVY(typedArrayQLLw0g, aAnYcst.oZ7qYn(), 0.0f);
        float fDUI85 = mY3jR.dUI84(typedArrayQLLw0g, "scaleX", aAnYcst.zPJpxWz(), 1.0f);
        float fDUI86 = mY3jR.dUI84(typedArrayQLLw0g, "scaleY", aAnYcst.qLLw0g(), 1.0f);
        float fDUI87 = mY3jR.dUI84(typedArrayQLLw0g, "translateX", aAnYcst.q1ORKN(), 0.0f);
        float fDUI88 = mY3jR.dUI84(typedArrayQLLw0g, "translateY", aAnYcst.uTIfLNK0(), 0.0f);
        String strRjljd6i = mY3jR.rjljd6i(typedArrayQLLw0g, aAnYcst.osx7Pl0E());
        if (strRjljd6i == null) {
            strRjljd6i = "";
        }
        typedArrayQLLw0g.recycle();
        mY3jR2.eszJ2B0a(strRjljd6i, fDUI84, fAXYSYCVY, fAXYSYCVY2, fDUI85, fDUI86, fDUI87, fDUI88, U080F.ivfTYNl());
    }

    public static final void osx7Pl0E(MY3jR mY3jR, Resources resources, Resources.Theme theme, AttributeSet attributeSet, LNd998w.MY3jR mY3jR2) {
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        TypedArray typedArrayQLLw0g = mY3jR.qLLw0g(resources, theme, attributeSet, aAnYcst.aXYSYCVY());
        String strRjljd6i = mY3jR.rjljd6i(typedArrayQLLw0g, aAnYcst.eLbhX59K());
        if (strRjljd6i == null) {
            strRjljd6i = "";
        }
        String str = strRjljd6i;
        String strRjljd6i2 = mY3jR.rjljd6i(typedArrayQLLw0g, aAnYcst.zDWsfFRp());
        List listIvfTYNl = strRjljd6i2 == null ? U080F.ivfTYNl() : JQAVH.eLbhX59K(mY3jR.eLbhX59K, strRjljd6i2, null, 2, null);
        typedArrayQLLw0g.recycle();
        LNd998w.MY3jR.aXYSYCVY(mY3jR2, str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, listIvfTYNl, 254, null);
    }

    public static final void rjljd6i(MY3jR mY3jR, Resources resources, Resources.Theme theme, AttributeSet attributeSet, LNd998w.MY3jR mY3jR2) {
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        TypedArray typedArrayQLLw0g = mY3jR.qLLw0g(resources, theme, attributeSet, aAnYcst.yxejkub());
        if (!Lx1jI.zPJpxWz(mY3jR.zPJpxWz(), "pathData")) {
            throw new IllegalArgumentException("No path data available");
        }
        String strRjljd6i = mY3jR.rjljd6i(typedArrayQLLw0g, aAnYcst.jAM6dcNA());
        if (strRjljd6i == null) {
            strRjljd6i = "";
        }
        String str = strRjljd6i;
        String strRjljd6i2 = mY3jR.rjljd6i(typedArrayQLLw0g, aAnYcst.rtsRj());
        List listIvfTYNl = strRjljd6i2 == null ? U080F.ivfTYNl() : JQAVH.eLbhX59K(mY3jR.eLbhX59K, strRjljd6i2, null, 2, null);
        z6zhp7pd.LNd998w lNd998wOsx7Pl0E = mY3jR.osx7Pl0E(typedArrayQLLw0g, theme, "fillColor", aAnYcst.rJCQt16(), 0);
        float fDUI84 = mY3jR.dUI84(typedArrayQLLw0g, "fillAlpha", aAnYcst.mTWLV(), 1.0f);
        int iAXYSYCVY = aXYSYCVY(mY3jR.oZ7qYn(typedArrayQLLw0g, "strokeLineCap", aAnYcst.bsO5Vo(), -1), DVb0tc.eszJ2B0a.eszJ2B0a());
        int iELbhX59K = eLbhX59K(mY3jR.oZ7qYn(typedArrayQLLw0g, "strokeLineJoin", aAnYcst.sMxPLer(), -1), ZCSXESq.eszJ2B0a.eszJ2B0a());
        float fDUI85 = mY3jR.dUI84(typedArrayQLLw0g, "strokeMiterLimit", aAnYcst.c1pvtY(), 1.0f);
        z6zhp7pd.LNd998w lNd998wOsx7Pl0E2 = mY3jR.osx7Pl0E(typedArrayQLLw0g, theme, "strokeColor", aAnYcst.n84TFkA9(), 0);
        float fDUI86 = mY3jR.dUI84(typedArrayQLLw0g, "strokeAlpha", aAnYcst.oyaOvpOs(), 1.0f);
        float fDUI87 = mY3jR.dUI84(typedArrayQLLw0g, "strokeWidth", aAnYcst.eImdmIyv(), 1.0f);
        float fDUI88 = mY3jR.dUI84(typedArrayQLLw0g, "trimPathEnd", aAnYcst.mK94T(), 1.0f);
        float fDUI89 = mY3jR.dUI84(typedArrayQLLw0g, "trimPathOffset", aAnYcst.nyeBEo(), 0.0f);
        float fDUI810 = mY3jR.dUI84(typedArrayQLLw0g, "trimPathStart", aAnYcst.wtGiK9b(), 0.0f);
        int iOZ7qYn = mY3jR.oZ7qYn(typedArrayQLLw0g, "fillType", aAnYcst.eTQUrp(), eszJ2B0a);
        typedArrayQLLw0g.recycle();
        mY3jR2.eLbhX59K(listIvfTYNl, iOZ7qYn == 0 ? QKCGraM.eszJ2B0a.aXYSYCVY() : QKCGraM.eszJ2B0a.eszJ2B0a(), str, ivfTYNl(lNd998wOsx7Pl0E), fDUI84, ivfTYNl(lNd998wOsx7Pl0E2), fDUI86, fDUI87, iAXYSYCVY, iELbhX59K, fDUI85, fDUI810, fDUI88, fDUI89);
    }

    public static final boolean zDWsfFRp(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 1 || (xmlPullParser.getDepth() < 1 && xmlPullParser.getEventType() == 3);
    }

    public static final XmlPullParser zPJpxWz(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }
}
