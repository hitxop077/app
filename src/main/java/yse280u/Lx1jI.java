package yse280u;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import kotlin.Unit;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final androidx.compose.ui.graphics.vector.LNd998w aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.AAnYcst aAnYcst, int i10, SFMiYa sFMiYa, int i11) throws XmlPullParserException, IOException {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(44534090, i11, -1, "androidx.compose.ui.res.vectorResource (VectorResources.android.kt:47)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        Resources resourcesEszJ2B0a = HicDZW.eszJ2B0a(sFMiYa, 0);
        Resources.Theme theme = context.getTheme();
        boolean zMTWLV = sFMiYa.mTWLV(resourcesEszJ2B0a) | ((((i11 & 112) ^ 48) > 32 && sFMiYa.n84TFkA9(i10)) || (i11 & 48) == 32) | sFMiYa.mTWLV(theme) | sFMiYa.mTWLV(resourcesEszJ2B0a.getConfiguration());
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = eLbhX59K(aAnYcst, theme, resourcesEszJ2B0a, i10);
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.ui.graphics.vector.LNd998w lNd998w = (androidx.compose.ui.graphics.vector.LNd998w) objSgXstV;
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return lNd998w;
    }

    public static final androidx.compose.ui.graphics.vector.LNd998w eLbhX59K(androidx.compose.ui.graphics.vector.LNd998w.AAnYcst aAnYcst, Resources.Theme theme, Resources resources, int i10) throws XmlPullParserException, IOException {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i10, typedValue, true);
        XmlResourceParser xml = resources.getXml(i10);
        ot87kr17.RFQ3AA8.zPJpxWz(xml);
        Unit unit = Unit.INSTANCE;
        return eszJ2B0a(theme, resources, xml, typedValue.changingConfigurations).aXYSYCVY();
    }

    public static final LNd998w.MY3jR eszJ2B0a(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i10) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        ot87kr17.MY3jR mY3jR = new ot87kr17.MY3jR(xmlResourceParser, 0, 2, null);
        androidx.compose.ui.graphics.vector.LNd998w.MY3jR mY3jREszJ2B0a = ot87kr17.RFQ3AA8.eszJ2B0a(mY3jR, resources, theme, attributeSetAsAttributeSet);
        int iDUI84 = 0;
        while (!ot87kr17.RFQ3AA8.zDWsfFRp(xmlResourceParser)) {
            iDUI84 = ot87kr17.RFQ3AA8.dUI84(mY3jR, resources, attributeSetAsAttributeSet, theme, mY3jREszJ2B0a, iDUI84);
            xmlResourceParser.next();
        }
        return new LNd998w.MY3jR(mY3jREszJ2B0a.osx7Pl0E(), i10);
    }
}
