package com.google.common.reflect;

import com.google.common.base.O5Z56VT6;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static Object eszJ2B0a(Class cls, InvocationHandler invocationHandler) {
        O5Z56VT6.uYRSwDm(invocationHandler);
        O5Z56VT6.zPJpxWz(cls.isInterface(), "%s is not an interface", cls);
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler));
    }
}
