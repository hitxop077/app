package z6zhp7pd;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public final ColorStateList aXYSYCVY;
    public int eLbhX59K;
    public final Shader eszJ2B0a;

    public LNd998w(Shader shader, ColorStateList colorStateList, int i10) {
        this.eszJ2B0a = shader;
        this.aXYSYCVY = colorStateList;
        this.eLbhX59K = i10;
    }

    public static LNd998w aXYSYCVY(int i10) {
        return new LNd998w(null, null, i10);
    }

    public static LNd998w dUI84(Resources resources, int i10, Resources.Theme theme) {
        try {
            return eszJ2B0a(resources, i10, theme);
        } catch (Exception unused) {
            return null;
        }
    }

    public static LNd998w eLbhX59K(ColorStateList colorStateList) {
        return new LNd998w(null, colorStateList, colorStateList.getDefaultColor());
    }

    public static LNd998w eszJ2B0a(Resources resources, int i10, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return zDWsfFRp(XbU7b.aXYSYCVY(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return eLbhX59K(RFQ3AA8.aXYSYCVY(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    public static LNd998w zDWsfFRp(Shader shader) {
        return new LNd998w(shader, null, 0);
    }

    public int ivfTYNl() {
        return this.eLbhX59K;
    }

    public boolean oZ7qYn() {
        return this.eszJ2B0a != null;
    }

    public Shader osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public boolean q1ORKN() {
        return oZ7qYn() || this.eLbhX59K != 0;
    }

    public void qLLw0g(int i10) {
        this.eLbhX59K = i10;
    }

    public boolean rjljd6i() {
        ColorStateList colorStateList;
        return this.eszJ2B0a == null && (colorStateList = this.aXYSYCVY) != null && colorStateList.isStateful();
    }

    public boolean zPJpxWz(int[] iArr) {
        if (!rjljd6i()) {
            return false;
        }
        ColorStateList colorStateList = this.aXYSYCVY;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.eLbhX59K) {
            return false;
        }
        this.eLbhX59K = colorForState;
        return true;
    }
}
