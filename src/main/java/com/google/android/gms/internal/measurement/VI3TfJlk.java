package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class VI3TfJlk {
    public static Iterator aXYSYCVY(Map map) {
        return new U080F(map.keySet().iterator());
    }

    public static O5Z56VT6 eszJ2B0a(VVpVRy vVpVRy, O5Z56VT6 o5z56vt6, ZSCv5 zSCv5, List list) {
        if (vVpVRy.qLLw0g(o5z56vt6.zDWsfFRp())) {
            O5Z56VT6 o5z56vt6DUI84 = vVpVRy.dUI84(o5z56vt6.zDWsfFRp());
            if (o5z56vt6DUI84 instanceof SFMiYa) {
                return ((SFMiYa) o5z56vt6DUI84).osx7Pl0E(zSCv5, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", o5z56vt6.zDWsfFRp()));
        }
        if (!"hasOwnProperty".equals(o5z56vt6.zDWsfFRp())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", o5z56vt6.zDWsfFRp()));
        }
        NkLCk.dUI84("hasOwnProperty", 1, list);
        return vVpVRy.qLLw0g(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp()) ? O5Z56VT6.n84TFkA9 : O5Z56VT6.bsO5Vo;
    }
}
