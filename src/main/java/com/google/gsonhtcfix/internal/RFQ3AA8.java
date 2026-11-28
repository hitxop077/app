package com.google.gsonhtcfix.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public GU39Hcg() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public HicDZW() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public JQAVH() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public final /* synthetic */ Constructor eszJ2B0a;

        public LNd998w(Constructor constructor) {
            this.eszJ2B0a = constructor;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public N1vNRFSd() {
        }
    }

    /* JADX INFO: renamed from: com.google.gsonhtcfix.internal.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0900RFQ3AA8 implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public final /* synthetic */ Class aXYSYCVY;
        public final /* synthetic */ Type eLbhX59K;
        public final com.google.gsonhtcfix.internal.JQAVH eszJ2B0a = com.google.gsonhtcfix.internal.JQAVH.eszJ2B0a();

        public C0900RFQ3AA8(Class cls, Type type) {
            this.aXYSYCVY = cls;
            this.eLbhX59K = type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public W7Cnq5() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements com.google.gsonhtcfix.internal.W7Cnq5 {
        public final /* synthetic */ Type eszJ2B0a;

        public XbU7b(Type type) {
            this.eszJ2B0a = type;
        }
    }

    public RFQ3AA8(Map map) {
        this.eszJ2B0a = map;
    }

    public final com.google.gsonhtcfix.internal.W7Cnq5 aXYSYCVY(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new LNd998w(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final com.google.gsonhtcfix.internal.W7Cnq5 eLbhX59K(Type type, Class cls) {
        if (!Collection.class.isAssignableFrom(cls)) {
            if (!Map.class.isAssignableFrom(cls)) {
                return null;
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new JQAVH();
            }
            return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(p641v0.MY3jR.aXYSYCVY(((ParameterizedType) type).getActualTypeArguments()[0]).eLbhX59K())) ? new AAnYcst() : new MY3jR();
        }
        if (SortedSet.class.isAssignableFrom(cls)) {
            return new N1vNRFSd();
        }
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new XbU7b(type);
        }
        if (Set.class.isAssignableFrom(cls)) {
            return new W7Cnq5();
        }
        return Queue.class.isAssignableFrom(cls) ? new GU39Hcg() : new HicDZW();
    }

    public com.google.gsonhtcfix.internal.W7Cnq5 eszJ2B0a(p641v0.MY3jR mY3jR) {
        Type typeZDWsfFRp = mY3jR.zDWsfFRp();
        Class clsELbhX59K = mY3jR.eLbhX59K();
        android.support.v4.media.MY3jR.eszJ2B0a(this.eszJ2B0a.get(typeZDWsfFRp));
        android.support.v4.media.MY3jR.eszJ2B0a(this.eszJ2B0a.get(clsELbhX59K));
        com.google.gsonhtcfix.internal.W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY(clsELbhX59K);
        if (w7Cnq5AXYSYCVY != null) {
            return w7Cnq5AXYSYCVY;
        }
        com.google.gsonhtcfix.internal.W7Cnq5 w7Cnq5ELbhX59K = eLbhX59K(typeZDWsfFRp, clsELbhX59K);
        return w7Cnq5ELbhX59K != null ? w7Cnq5ELbhX59K : zDWsfFRp(typeZDWsfFRp, clsELbhX59K);
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }

    public final com.google.gsonhtcfix.internal.W7Cnq5 zDWsfFRp(Type type, Class cls) {
        return new C0900RFQ3AA8(cls, type);
    }
}
