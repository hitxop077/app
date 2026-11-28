package retrofit2;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RNKsLmd implements AfGFIA {
    public static final AfGFIA eLbhX59K = new RNKsLmd();

    public static Annotation[] eszJ2B0a(Annotation[] annotationArr) {
        if (I1KGSb0S.q1ORKN(annotationArr, AfGFIA.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = eLbhX59K;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class annotationType() {
        return AfGFIA.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof AfGFIA;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + AfGFIA.class.getName() + "()";
    }
}
