package com.paytm.eventflux.sdk;

import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final Gson aXYSYCVY = new Gson();

    public final boolean aXYSYCVY(JQAVH publisher, HashMap publisherMap) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(publisherMap, "publisherMap");
        if (publisherMap.containsKey(Integer.valueOf(publisher.hashCode()))) {
            return true;
        }
        if (FtRxP0tp.dUI84()) {
            throw new RuntimeException("Publisher not registered!");
        }
        return false;
    }

    public final boolean eLbhX59K(JQAVH publisher, HashMap publisherMap, HicDZW eventType) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(publisherMap, "publisherMap");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        List list = (List) publisherMap.get(Integer.valueOf(publisher.hashCode()));
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (Intrinsics.areEqual((HicDZW) obj2, eventType)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (HicDZW) obj;
        }
        if (obj != null) {
            return true;
        }
        if (!FtRxP0tp.dUI84()) {
            Objects.toString(eventType);
            return false;
        }
        throw new RuntimeException("Publisher not registered for event type : " + eventType);
    }

    public final Gson eszJ2B0a() {
        return aXYSYCVY;
    }

    public final synchronized MY3jR ivfTYNl(JQAVH publisher, String jsonString, XbU7b xbU7b, HashMap publisherMap, p525r5.XbU7b xbU7b2) {
        HicDZW hicDZW;
        Object next;
        try {
            Intrinsics.checkNotNullParameter(publisher, "publisher");
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            Intrinsics.checkNotNullParameter(publisherMap, "publisherMap");
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                int i10 = jSONObject.getInt("brKey");
                String string = jSONObject.getString("brData");
                List list = (List) publisherMap.get(Integer.valueOf(publisher.hashCode()));
                if (list != null) {
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((HicDZW) next).getValue() != i10);
                    hicDZW = (HicDZW) next;
                } else {
                    hicDZW = null;
                }
                if (hicDZW == null) {
                    if (!FtRxP0tp.dUI84()) {
                        return null;
                    }
                    throw new RuntimeException("Publisher not registered for event id : " + i10);
                }
                HicDZW hicDZWAXYSYCVY = xbU7b != null ? xbU7b.aXYSYCVY(i10) : null;
                if (hicDZWAXYSYCVY != null) {
                    if (xbU7b.eszJ2B0a(hicDZWAXYSYCVY) == null) {
                        return new MY3jR(hicDZWAXYSYCVY, null, publisher);
                    }
                    try {
                        Class clsEszJ2B0a = xbU7b.eszJ2B0a(hicDZWAXYSYCVY);
                        Intrinsics.checkNotNull(clsEszJ2B0a);
                        GU39Hcg gU39Hcg = (GU39Hcg) aXYSYCVY.fromJson("{}", clsEszJ2B0a);
                        Intrinsics.checkNotNull(string);
                        return new MY3jR(hicDZWAXYSYCVY, gU39Hcg.parseJson(string), publisher);
                    } catch (Exception e10) {
                        if (xbU7b2 != null) {
                            xbU7b2.dUI84(publisher.getPublisherName(), hicDZWAXYSYCVY, e10.toString());
                        }
                    }
                } else {
                    if (FtRxP0tp.dUI84()) {
                        throw new RuntimeException("Invalid event id " + i10 + " for input " + jsonString);
                    }
                    if (xbU7b2 != null) {
                        xbU7b2.osx7Pl0E(publisher.getPublisherName(), i10);
                    }
                }
                return null;
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean zDWsfFRp(HicDZW eventType, GU39Hcg gU39Hcg, XbU7b xbU7b) {
        Class clsEszJ2B0a;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (gU39Hcg == null) {
            return true;
        }
        if ((xbU7b != null ? xbU7b.eszJ2B0a(eventType) : null) == null || xbU7b == null || (clsEszJ2B0a = xbU7b.eszJ2B0a(eventType)) == null || clsEszJ2B0a.isInstance(gU39Hcg)) {
            return true;
        }
        if (FtRxP0tp.dUI84()) {
            throw new RuntimeException("Model defined in eventTypeModelMap is different!");
        }
        return false;
    }
}
