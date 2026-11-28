package k09j3zn;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import androidx.transition.ArcMotion;
import androidx.transition.AutoTransition;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeClipBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeScroll;
import androidx.transition.ChangeTransform;
import androidx.transition.Explode;
import androidx.transition.Fade;
import androidx.transition.PathMotion;
import androidx.transition.PatternPathMotion;
import androidx.transition.Slide;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.io.IOException;
import java.lang.reflect.Constructor;
import net.one97.storefront.modal.sfcommon.Item;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RkdvoZ {
    public static final Class[] aXYSYCVY = {Context.class, AttributeSet.class};
    public static final androidx.collection.MY3jR eLbhX59K = new androidx.collection.MY3jR();
    public final Context eszJ2B0a;

    public RkdvoZ(Context context) {
        this.eszJ2B0a = context;
    }

    public static RkdvoZ eLbhX59K(Context context) {
        return new RkdvoZ(context);
    }

    public final Transition aXYSYCVY(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        Transition transitionSet;
        int depth = xmlPullParser.getDepth();
        TransitionSet transitionSet2 = transition instanceof TransitionSet ? (TransitionSet) transition : null;
        loop0: while (true) {
            transitionSet = null;
            while (true) {
                int next = xmlPullParser.next();
                if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                    break loop0;
                }
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if ("fade".equals(name)) {
                        transitionSet = new Fade(this.eszJ2B0a, attributeSet);
                    } else if ("changeBounds".equals(name)) {
                        transitionSet = new ChangeBounds(this.eszJ2B0a, attributeSet);
                    } else if ("slide".equals(name)) {
                        transitionSet = new Slide(this.eszJ2B0a, attributeSet);
                    } else if ("explode".equals(name)) {
                        transitionSet = new Explode(this.eszJ2B0a, attributeSet);
                    } else if ("changeImageTransform".equals(name)) {
                        transitionSet = new ChangeImageTransform(this.eszJ2B0a, attributeSet);
                    } else if ("changeTransform".equals(name)) {
                        transitionSet = new ChangeTransform(this.eszJ2B0a, attributeSet);
                    } else if ("changeClipBounds".equals(name)) {
                        transitionSet = new ChangeClipBounds(this.eszJ2B0a, attributeSet);
                    } else if ("autoTransition".equals(name)) {
                        transitionSet = new AutoTransition(this.eszJ2B0a, attributeSet);
                    } else if ("changeScroll".equals(name)) {
                        transitionSet = new ChangeScroll(this.eszJ2B0a, attributeSet);
                    } else if ("transitionSet".equals(name)) {
                        transitionSet = new TransitionSet(this.eszJ2B0a, attributeSet);
                    } else if ("transition".equals(name)) {
                        transitionSet = (Transition) eszJ2B0a(attributeSet, Transition.class, "transition");
                    } else if ("targets".equals(name)) {
                        zDWsfFRp(xmlPullParser, attributeSet, transition);
                    } else if ("arcMotion".equals(name)) {
                        if (transition == null) {
                            throw new RuntimeException("Invalid use of arcMotion element");
                        }
                        transition.jwHWK(new ArcMotion(this.eszJ2B0a, attributeSet));
                    } else if ("pathMotion".equals(name)) {
                        if (transition == null) {
                            throw new RuntimeException("Invalid use of pathMotion element");
                        }
                        transition.jwHWK((PathMotion) eszJ2B0a(attributeSet, PathMotion.class, "pathMotion"));
                    } else {
                        if (!"patternPathMotion".equals(name)) {
                            throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                        }
                        if (transition == null) {
                            throw new RuntimeException("Invalid use of patternPathMotion element");
                        }
                        transition.jwHWK(new PatternPathMotion(this.eszJ2B0a, attributeSet));
                    }
                    if (transitionSet == null) {
                        continue;
                    } else {
                        if (!xmlPullParser.isEmptyElementTag()) {
                            aXYSYCVY(xmlPullParser, attributeSet, transitionSet);
                        }
                        if (transitionSet2 != null) {
                            break;
                        }
                        if (transition != null) {
                            throw new InflateException("Could not add transition to another transition.");
                        }
                    }
                }
            }
            transitionSet2.xAepMXB(transitionSet);
        }
        return transitionSet;
    }

    public final Object eszJ2B0a(AttributeSet attributeSet, Class cls, String str) {
        Object objNewInstance;
        Class<? extends U> clsAsSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, Item.KEY_CLASS);
        if (attributeValue == null) {
            throw new InflateException(str + " tag must have a 'class' attribute");
        }
        try {
            androidx.collection.MY3jR mY3jR = eLbhX59K;
            synchronized (mY3jR) {
                try {
                    Constructor constructor = (Constructor) mY3jR.get(attributeValue);
                    if (constructor == null && (clsAsSubclass = Class.forName(attributeValue, false, this.eszJ2B0a.getClassLoader()).asSubclass(cls)) != 0) {
                        constructor = clsAsSubclass.getConstructor(aXYSYCVY);
                        constructor.setAccessible(true);
                        mY3jR.put(attributeValue, constructor);
                    }
                    objNewInstance = constructor.newInstance(this.eszJ2B0a, attributeSet);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return objNewInstance;
        } catch (Exception e10) {
            throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e10);
        }
    }

    public Transition ivfTYNl(int i10) {
        XmlResourceParser xml = this.eszJ2B0a.getResources().getXml(i10);
        try {
            try {
                Transition transitionAXYSYCVY = aXYSYCVY(xml, Xml.asAttributeSet(xml), null);
                xml.close();
                return transitionAXYSYCVY;
            } catch (IOException e10) {
                throw new InflateException(xml.getPositionDescription() + ": " + e10.getMessage(), e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException(e11.getMessage(), e11);
            }
        } catch (Throwable th2) {
            xml.close();
            throw th2;
        }
    }

    public final void zDWsfFRp(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (!xmlPullParser.getName().equals("target")) {
                    throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                }
                TypedArray typedArrayObtainStyledAttributes = this.eszJ2B0a.obtainStyledAttributes(attributeSet, NUIvmoc.eszJ2B0a);
                int iOZ7qYn = z6zhp7pd.Lx1jI.oZ7qYn(typedArrayObtainStyledAttributes, xmlPullParser, "targetId", 1, 0);
                if (iOZ7qYn != 0) {
                    transition.zDWsfFRp(iOZ7qYn);
                } else {
                    int iOZ7qYn2 = z6zhp7pd.Lx1jI.oZ7qYn(typedArrayObtainStyledAttributes, xmlPullParser, "excludeId", 2, 0);
                    if (iOZ7qYn2 != 0) {
                        transition.wtGiK9b(iOZ7qYn2, true);
                    } else {
                        String strRjljd6i = z6zhp7pd.Lx1jI.rjljd6i(typedArrayObtainStyledAttributes, xmlPullParser, "targetName", 4);
                        if (strRjljd6i != null) {
                            transition.oZ7qYn(strRjljd6i);
                        } else {
                            String strRjljd6i2 = z6zhp7pd.Lx1jI.rjljd6i(typedArrayObtainStyledAttributes, xmlPullParser, "excludeName", 5);
                            if (strRjljd6i2 != null) {
                                transition.fk0tr(strRjljd6i2, true);
                            } else {
                                String strRjljd6i3 = z6zhp7pd.Lx1jI.rjljd6i(typedArrayObtainStyledAttributes, xmlPullParser, "excludeClass", 3);
                                if (strRjljd6i3 != null) {
                                    try {
                                        transition.gA0EO(Class.forName(strRjljd6i3), true);
                                    } catch (ClassNotFoundException e10) {
                                        typedArrayObtainStyledAttributes.recycle();
                                        throw new RuntimeException("Could not create " + strRjljd6i3, e10);
                                    }
                                } else {
                                    String strRjljd6i4 = z6zhp7pd.Lx1jI.rjljd6i(typedArrayObtainStyledAttributes, xmlPullParser, "targetClass", 0);
                                    if (strRjljd6i4 != null) {
                                        transition.osx7Pl0E(Class.forName(strRjljd6i4));
                                    }
                                }
                            }
                        }
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
