package com.google.common.reflect;

import com.google.common.collect.NrgHOGN;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public final Set eszJ2B0a = NrgHOGN.osx7Pl0E();

    public final void eszJ2B0a(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && this.eszJ2B0a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        ivfTYNl((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        osx7Pl0E((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        zDWsfFRp((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        aXYSYCVY((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            throw new AssertionError("Unknown type: " + type);
                        }
                        eLbhX59K((GenericArrayType) type);
                    }
                } catch (Throwable th2) {
                    this.eszJ2B0a.remove(type);
                    throw th2;
                }
            }
        }
    }

    public abstract void ivfTYNl(TypeVariable typeVariable);

    public abstract void osx7Pl0E(WildcardType wildcardType);

    public void aXYSYCVY(Class cls) {
    }

    public void eLbhX59K(GenericArrayType genericArrayType) {
    }

    public void zDWsfFRp(ParameterizedType parameterizedType) {
    }
}
