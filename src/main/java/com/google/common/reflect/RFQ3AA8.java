package com.google.common.reflect;

import com.google.common.base.O5Z56VT6;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        O5Z56VT6.zPJpxWz(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
