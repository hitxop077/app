package com.google.common.reflect;

import com.google.common.base.O5Z56VT6;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements AnnotatedElement, Member {
    public static final boolean eLbhX59K = aXYSYCVY();
    public final Member aXYSYCVY;
    public final AccessibleObject eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends MY3jR {
        public final Method zDWsfFRp;

        public AAnYcst(Method method) {
            super(method);
            this.zDWsfFRp = method;
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0879MY3jR extends MY3jR {
        public final Constructor zDWsfFRp;

        public C0879MY3jR(Constructor constructor) {
            super(constructor);
            this.zDWsfFRp = constructor;
        }

        public Type[] eLbhX59K() {
            Type[] genericParameterTypes = this.zDWsfFRp.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !zDWsfFRp()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.zDWsfFRp.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }

        public final boolean zDWsfFRp() {
            Class declaringClass = this.zDWsfFRp.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            Method enclosingMethod = declaringClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                return !Modifier.isStatic(enclosingMethod.getModifiers());
            }
            return (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MY3jR(AccessibleObject accessibleObject) {
        O5Z56VT6.uYRSwDm(accessibleObject);
        this.eszJ2B0a = accessibleObject;
        this.aXYSYCVY = (Member) accessibleObject;
    }

    public static boolean aXYSYCVY() {
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof MY3jR) {
            MY3jR mY3jR = (MY3jR) obj;
            if (eszJ2B0a().equals(mY3jR.eszJ2B0a()) && this.aXYSYCVY.equals(mY3jR.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    public abstract XbU7b eszJ2B0a();

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation getAnnotation(Class cls) {
        return this.eszJ2B0a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.eszJ2B0a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.eszJ2B0a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class getDeclaringClass() {
        return this.aXYSYCVY.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.aXYSYCVY.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.aXYSYCVY.getName();
    }

    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class cls) {
        return this.eszJ2B0a.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.aXYSYCVY.isSynthetic();
    }

    public String toString() {
        return this.aXYSYCVY.toString();
    }
}
