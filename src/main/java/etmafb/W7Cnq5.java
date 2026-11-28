package etmafb;

import android.content.Context;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 {
    public static HashMap aXYSYCVY;
    public HashMap eszJ2B0a = new HashMap();

    static {
        HashMap map = new HashMap();
        aXYSYCVY = map;
        try {
            map.put("KeyAttribute", N1vNRFSd.class.getConstructor(null));
            aXYSYCVY.put("KeyPosition", GU39Hcg.class.getConstructor(null));
            aXYSYCVY.put("KeyCycle", XbU7b.class.getConstructor(null));
            aXYSYCVY.put("KeyTimeCycle", JQAVH.class.getConstructor(null));
            aXYSYCVY.put("KeyTrigger", Lx1jI.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    public W7Cnq5() {
    }

    public void aXYSYCVY(VVpVRy vVpVRy) {
        ArrayList arrayList = (ArrayList) this.eszJ2B0a.get(Integer.valueOf(vVpVRy.eLbhX59K));
        if (arrayList != null) {
            vVpVRy.aXYSYCVY(arrayList);
        }
        ArrayList<LNd998w> arrayList2 = (ArrayList) this.eszJ2B0a.get(-1);
        if (arrayList2 != null) {
            for (LNd998w lNd998w : arrayList2) {
                if (lNd998w.osx7Pl0E(((ConstraintLayout.LayoutParams) vVpVRy.aXYSYCVY.getLayoutParams()).htsFy)) {
                    vVpVRy.eszJ2B0a(lNd998w);
                }
            }
        }
    }

    public void eLbhX59K(LNd998w lNd998w) {
        if (!this.eszJ2B0a.containsKey(Integer.valueOf(lNd998w.aXYSYCVY))) {
            this.eszJ2B0a.put(Integer.valueOf(lNd998w.aXYSYCVY), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) this.eszJ2B0a.get(Integer.valueOf(lNd998w.aXYSYCVY));
        if (arrayList != null) {
            arrayList.add(lNd998w);
        }
    }

    public void eszJ2B0a(VVpVRy vVpVRy) {
        ArrayList arrayList = (ArrayList) this.eszJ2B0a.get(-1);
        if (arrayList != null) {
            vVpVRy.aXYSYCVY(arrayList);
        }
    }

    public ArrayList zDWsfFRp(int i10) {
        return (ArrayList) this.eszJ2B0a.get(Integer.valueOf(i10));
    }

    public W7Cnq5(Context context, XmlPullParser xmlPullParser) {
        HashMap map;
        HashMap map2;
        try {
            int eventType = xmlPullParser.getEventType();
            LNd998w lNd998w = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    if (aXYSYCVY.containsKey(name)) {
                        try {
                            Constructor constructor = (Constructor) aXYSYCVY.get(name);
                            if (constructor != null) {
                                LNd998w lNd998w2 = (LNd998w) constructor.newInstance(null);
                                try {
                                    lNd998w2.ivfTYNl(context, Xml.asAttributeSet(xmlPullParser));
                                    eLbhX59K(lNd998w2);
                                } catch (Exception unused) {
                                }
                                lNd998w = lNd998w2;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (lNd998w != null && (map2 = lNd998w.ivfTYNl) != null) {
                            androidx.constraintlayout.widget.MY3jR.oZ7qYn(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && lNd998w != null && (map = lNd998w.ivfTYNl) != null) {
                        androidx.constraintlayout.widget.MY3jR.oZ7qYn(context, xmlPullParser, map);
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
