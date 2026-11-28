package p563se;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Xml;
import android.view.View;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR implements AXWzg4r.MY3jR {

    /* JADX INFO: renamed from: se.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C2243MY3jR {
        public int aXYSYCVY;
        public int eszJ2B0a;

        public C2243MY3jR() {
        }
    }

    public final Map aXYSYCVY(Resources resources, int i10) {
        XmlResourceParser layout = resources.getLayout(i10);
        try {
            return eLbhX59K(layout, Xml.asAttributeSet(layout));
        } catch (IOException | XmlPullParserException e10) {
            e10.getMessage();
            return new HashMap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[PHI: r6
  0x0056: PHI (r6v2 int) = (r6v1 int), (r6v5 int) binds: [B:14:0x0040, B:22:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    public final Map eLbhX59K(XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        HashMap map = new HashMap();
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            if (eventType == 1) {
                z10 = true;
            } else if (eventType == 2) {
                String name2 = xmlPullParser.getName();
                if (name2.equals(TooltipItemAddressModel.TYPE_ITEM)) {
                    Pair pairZDWsfFRp = zDWsfFRp(attributeSet);
                    if (pairZDWsfFRp != null) {
                        map.put((Integer) pairZDWsfFRp.first, (C2243MY3jR) pairZDWsfFRp.second);
                    }
                } else if (name2.equals("menu")) {
                    i10++;
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals("menu") && (i10 = i10 - 1) <= 0) {
                z10 = true;
            }
            eventType = xmlPullParser.next();
        }
        return map;
    }

    @Override // se.AXWzg4r.MY3jR
    public View eszJ2B0a(View view, AttributeSet attributeSet) {
        String attributeValue;
        if (view != null && getViewType().isInstance(view)) {
            Resources resources = view.getContext().getResources();
            BottomNavigationView bottomNavigationView = (BottomNavigationView) view;
            for (int i10 = 0; i10 < attributeSet.getAttributeCount(); i10++) {
                String attributeName = attributeSet.getAttributeName(i10);
                attributeName.getClass();
                if ((attributeName.equals("menu") || attributeName.equals("app:menu")) && (attributeValue = attributeSet.getAttributeValue(i10)) != null && attributeValue.startsWith("@")) {
                    for (Map.Entry entry : aXYSYCVY(resources, attributeSet.getAttributeResourceValue(i10, 0)).entrySet()) {
                        if (((C2243MY3jR) entry.getValue()).eszJ2B0a != 0) {
                            bottomNavigationView.getMenu().findItem(((Integer) entry.getKey()).intValue()).setTitle(resources.getString(((C2243MY3jR) entry.getValue()).eszJ2B0a));
                        }
                        if (((C2243MY3jR) entry.getValue()).aXYSYCVY != 0) {
                            bottomNavigationView.getMenu().findItem(((Integer) entry.getKey()).intValue()).setTitleCondensed(resources.getString(((C2243MY3jR) entry.getValue()).aXYSYCVY));
                        }
                    }
                }
            }
        }
        return view;
    }

    @Override // se.AXWzg4r.MY3jR
    public Class getViewType() {
        return BottomNavigationView.class;
    }

    public final Pair zDWsfFRp(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int attributeResourceValue = 0;
        C2243MY3jR c2243MY3jR = null;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = attributeSet.getAttributeName(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "android:title":
                case "title":
                    String attributeValue = attributeSet.getAttributeValue(i10);
                    if (attributeValue == null || !attributeValue.startsWith("@")) {
                        break;
                    } else {
                        if (c2243MY3jR == null) {
                            c2243MY3jR = new C2243MY3jR();
                        }
                        c2243MY3jR.eszJ2B0a = attributeSet.getAttributeResourceValue(i10, 0);
                        break;
                    }
                    break;
                case "id":
                case "android:id":
                    attributeResourceValue = attributeSet.getAttributeResourceValue(i10, 0);
                    break;
                case "titleCondensed":
                case "android:titleCondensed":
                    String attributeValue2 = attributeSet.getAttributeValue(i10);
                    if (attributeValue2 == null || !attributeValue2.startsWith("@")) {
                        break;
                    } else {
                        if (c2243MY3jR == null) {
                            c2243MY3jR = new C2243MY3jR();
                        }
                        c2243MY3jR.aXYSYCVY = attributeSet.getAttributeResourceValue(i10, 0);
                        break;
                    }
                    break;
            }
        }
        if (attributeResourceValue == 0 || c2243MY3jR == null) {
            return null;
        }
        return new Pair(Integer.valueOf(attributeResourceValue), c2243MY3jR);
    }
}
